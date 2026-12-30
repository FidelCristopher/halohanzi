package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab100Stage1Part1Exercises = listOf(
    Exercise(
        id = "u100_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们的想法相同。",
        targetPinyin = "Wǒmende xiǎngfǎ xiāngtóng.",
        targetTranslation = "Pemikiran kita sama.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("想法:xiǎngfǎ", "相同。:xiāngtóng.", "我们的:Wǒmende"),
        correctAnswer = "我们的,想法,相同。",
        audioToSpeak = "我们的想法相同。"
    ),
    Exercise(
        id = "u100_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他们穿同样的衣服。",
        targetPinyin = "Tāmen chuān tóngyàng de yīfu.",
        targetTranslation = "Mereka memakai baju yang sama.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("衣服。:yīfu.", "他们:Tāmen", "穿:chuān", "同样:tóngyàng", "的:de"),
        correctAnswer = "他们,穿,同样,的,衣服。",
        audioToSpeak = "他们穿同样的衣服。"
    ),
    Exercise(
        id = "u100_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们的想法相同。",
        targetPinyin = "Wǒmende xiǎngfǎ xiāngtóng.",
        targetTranslation = "Pemikiran kita sama.",
        sentenceWithBlank = "____ 想法 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们的:Wǒmende", "相同。:xiāngtóng.", "想法:xiǎngfǎ", "衣服。:yīfu."),
        correctAnswer = "我们的,相同。",
        audioToSpeak = "我们的想法相同。"
    ),
    Exercise(
        id = "u100_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他们穿同样的衣服。",
        targetPinyin = "Tāmen chuān tóngyàng de yīfu.",
        targetTranslation = "Mereka memakai baju yang sama.",
        sentenceWithBlank = "____ 穿 同样 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他们:Tāmen", "衣服。:yīfu.", "穿:chuān", "同样:tóngyàng"),
        correctAnswer = "他们,衣服。",
        audioToSpeak = "他们穿同样的衣服。"
    ),
    Exercise(
        id = "u100_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "相比",
        targetPinyin = "xiāngbǐ",
        targetTranslation = "Dibandingkan dengan",
        correctAnswer = "Dibandingkan dengan",
        audioToSpeak = "相比",
        pictureOptions = listOf(
            PictureOption("u100_s1_p1_opt1_1", "Dibandingkan dengan", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u100_s1_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u100_s1_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u100_s1_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u100_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "相同",
        targetPinyin = "xiāngtóng",
        targetTranslation = "Sama / identik",
        correctAnswer = "Sama / identik",
        audioToSpeak = "相同",
        pictureOptions = listOf(
            PictureOption("u100_s1_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u100_s1_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u100_s1_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u100_s1_p1_opt2_1", "Sama / identik", "", R.drawable.art_two_friends, true)
        )
    ),

    Exercise(
        id = "u100_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "同样",
        targetPinyin = "tóngyàng",
        targetTranslation = "Sama / serupa",
        correctAnswer = "Sama / serupa",
        audioToSpeak = "同样",
        pictureOptions = listOf(
            PictureOption("u100_s1_p1_q3_pc1_opt3", "Sama / serupa", "", R.drawable.art_two_friends, true),
            PictureOption("u100_s1_p1_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u100_s1_p1_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u100_s1_p1_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u100_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u100_s1_p1_m3_1", "相比", "xiāngbǐ", "Dibandingkan dengan"),
            MatchPairItem("u100_s1_p1_m3_2", "相同", "xiāngtóng", "Sama / identik"),
            MatchPairItem("u100_s1_p1_m3_3", "同样", "tóngyàng", "Sama / serupa")
        )
    ),

    Exercise(
        id = "u100_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Dibandingkan dengan",
        sentenceWithBlank = "相比 (________)",
        targetHanzi = "相比",
        targetPinyin = "xiāngbǐ",
        correctAnswer = "xiangbi",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "b", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "相比"
    ),

    Exercise(
        id = "u100_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sama / identik",
        sentenceWithBlank = "相同 (________)",
        targetHanzi = "相同",
        targetPinyin = "xiāngtóng",
        correctAnswer = "xiangtong",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "t", "o", "e", "u", "h", "s", "l"),
        audioToSpeak = "相同"
    ),

    Exercise(
        id = "u100_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们的 想法 相同。",
        targetPinyin = "Wǒmende xiǎngfǎ xiāngtóng.",
        targetTranslation = "Pemikiran kita sama.",
        correctAnswer = "Pemikiran kita sama.",
        audioToSpeak = "我们的想法相同。",
        options = listOf(
            "Pemikiran kita sama.",
            "Ini hanya teman biasa.",
            "Apa ciri khas tempat ini?",
            "Apa perbedaan antara kedua kata ini?"
        )
    ),

    Exercise(
        id = "u100_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他们 穿 同样 的 衣服。",
        targetPinyin = "Tāmen chuān tóngyàng de yīfu.",
        targetTranslation = "Mereka memakai baju yang sama.",
        correctAnswer = "Mereka memakai baju yang sama.",
        illustrationRes = 0,
        audioToSpeak = "他们穿同样的衣服。",
        options = listOf(
            "Mereka memakai baju yang sama.",
            "Apa perbedaan antara kedua kata ini?",
            "Meskipun biasa saja, tetapi sangat enak dipakai.",
            "Dia adalah siswa yang unggul."
        )
    ),

    Exercise(
        id = "u100_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pemikiran kita sama.",
        targetHanzi = "我们的 想法 相同。",
        targetPinyin = "Wǒmende xiǎngfǎ xiāngtóng.",
        wordChips = listOf("想法:xiǎngfǎ", "相同。:xiāngtóng.", "我们的:Wǒmende"),
        correctAnswer = "我们的,想法,相同。",
        illustrationRes = 0,
        audioToSpeak = "我们的想法相同。"
    ),

    Exercise(
        id = "u100_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mereka memakai baju yang sama.",
        targetHanzi = "他们 穿 同样 的 衣服。",
        targetPinyin = "Tāmen chuān tóngyàng de yīfu.",
        wordChips = listOf("衣服。:yīfu.", "他们:Tāmen", "穿:chuān", "同样:tóngyàng", "的:de"),
        correctAnswer = "他们,穿,同样,的,衣服。",
        audioToSpeak = "他们穿同样的衣服。"
    )
)

val bab100Stage1Part2Exercises = listOf(
    Exercise(
        id = "u100_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "相同",
        targetPinyin = "xiāngtóng",
        targetTranslation = "Sama / identik",
        correctAnswer = "Sama / identik",
        audioToSpeak = "相同",
        pictureOptions = listOf(
            PictureOption("u100_s1_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u100_s1_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u100_s1_p2_opt1_1", "Sama / identik", "", R.drawable.art_two_friends, true),
            PictureOption("u100_s1_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u100_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "同样",
        targetPinyin = "tóngyàng",
        targetTranslation = "Sama / serupa",
        correctAnswer = "Sama / serupa",
        audioToSpeak = "同样",
        pictureOptions = listOf(
            PictureOption("u100_s1_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u100_s1_p2_opt2_1", "Sama / serupa", "", R.drawable.art_two_friends, true),
            PictureOption("u100_s1_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u100_s1_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u100_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "相比",
        targetPinyin = "xiāngbǐ",
        targetTranslation = "Dibandingkan dengan",
        correctAnswer = "Dibandingkan dengan",
        audioToSpeak = "相比",
        pictureOptions = listOf(
            PictureOption("u100_s1_p2_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u100_s1_p2_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u100_s1_p2_q3_pc1_opt3", "Dibandingkan dengan", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u100_s1_p2_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u100_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u100_s1_p2_m3_1", "相比", "xiāngbǐ", "Dibandingkan dengan"),
            MatchPairItem("u100_s1_p2_m3_2", "相同", "xiāngtóng", "Sama / identik"),
            MatchPairItem("u100_s1_p2_m3_3", "同样", "tóngyàng", "Sama / serupa")
        )
    ),

    Exercise(
        id = "u100_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sama / identik",
        sentenceWithBlank = "相同 (________)",
        targetHanzi = "相同",
        targetPinyin = "xiāngtóng",
        correctAnswer = "xiangtong",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "t", "o", "e", "u", "h", "s", "l"),
        audioToSpeak = "相同"
    ),

    Exercise(
        id = "u100_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sama / serupa",
        sentenceWithBlank = "同样 (________)",
        targetHanzi = "同样",
        targetPinyin = "tóngyàng",
        correctAnswer = "tongyang",
        keyboardKeys = listOf("t", "o", "n", "g", "y", "a", "e", "i", "u", "h", "s", "l"),
        audioToSpeak = "同样"
    ),

    Exercise(
        id = "u100_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "和 去年 相比， 今年 更 热。",
        targetPinyin = "Hé qùnián xiāngbǐ, jīnnián gèng rè.",
        targetTranslation = "Dibandingkan tahun lalu, tahun ini lebih panas.",
        correctAnswer = "Dibandingkan tahun lalu, tahun ini lebih panas.",
        audioToSpeak = "和去年相比，今年更热。",
        options = listOf(
            "Dibandingkan tahun lalu, tahun ini lebih panas.",
            "Apa ciri khas tempat ini?",
            "Apa perbedaan antara kedua kata ini?",
            "Meskipun biasa saja, tetapi sangat enak dipakai."
        )
    ),

    Exercise(
        id = "u100_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这两个 词 的 意思 基本 相同。",
        targetPinyin = "Zhèliǎnggè cí de yìsi jīběn xiāngtóng.",
        targetTranslation = "Arti kedua kata ini pada dasarnya sama.",
        correctAnswer = "Arti kedua kata ini pada dasarnya sama.",
        illustrationRes = 0,
        audioToSpeak = "这两个词的意思基本相同。",
        options = listOf(
            "Arti kedua kata ini pada dasarnya sama.",
            "Meskipun biasa saja, tetapi sangat enak dipakai.",
            "Dia adalah siswa yang unggul.",
            "Tas ini sungguh sepadan harganya!"
        )
    ),

    Exercise(
        id = "u100_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dibandingkan tahun lalu, tahun ini lebih panas.",
        targetHanzi = "和 去年 相比， 今年 更 热。",
        targetPinyin = "Hé qùnián xiāngbǐ, jīnnián gèng rè.",
        wordChips = listOf("去年:qùnián", "和:Hé", "相比，:xiāngbǐ,", "更:gèng", "热。:rè.", "今年:jīnnián"),
        correctAnswer = "和,去年,相比，,今年,更,热。",
        illustrationRes = 0,
        audioToSpeak = "和去年相比，今年更热。"
    ),

    Exercise(
        id = "u100_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Arti kedua kata ini pada dasarnya sama.",
        targetHanzi = "这两个 词 的 意思 基本 相同。",
        targetPinyin = "Zhèliǎnggè cí de yìsi jīběn xiāngtóng.",
        wordChips = listOf("的:de", "意思:yìsi", "这两个:Zhèliǎnggè", "词:cí", "相同。:xiāngtóng.", "基本:jīběn"),
        correctAnswer = "这两个,词,的,意思,基本,相同。",
        audioToSpeak = "这两个词的意思基本相同。"
    )
)
