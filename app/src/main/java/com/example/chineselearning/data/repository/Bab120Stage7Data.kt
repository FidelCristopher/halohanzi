package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab120Stage7Part1Exercises = listOf(
    Exercise(
        id = "u120_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个小男孩很调皮。",
        targetPinyin = "Zhège xiǎonánhái hěn tiáopí.",
        targetTranslation = "Anak laki-laki kecil ini sangat nakal.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("这个:Zhège", "很:hěn", "调皮。:tiáopí.", "小男孩:xiǎonánhái"),
        correctAnswer = "这个,小男孩,很,调皮。",
        audioToSpeak = "这个小男孩很调皮。"
    ),
    Exercise(
        id = "u120_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "球滚到桌子下面。",
        targetPinyin = "Qiú gǔn dào zhuōzi xiàmiàn.",
        targetTranslation = "Bola berguling ke bawah meja.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("桌子:zhuōzi", "球:Qiú", "到:dào", "滚:gǔn", "下面。:xiàmiàn."),
        correctAnswer = "球,滚,到,桌子,下面。",
        audioToSpeak = "球滚到桌子下面。"
    ),
    Exercise(
        id = "u120_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个小男孩很调皮。",
        targetPinyin = "Zhège xiǎonánhái hěn tiáopí.",
        targetTranslation = "Anak laki-laki kecil ini sangat nakal.",
        sentenceWithBlank = "____ 小男孩 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "调皮。:tiáopí.", "很:hěn", "小男孩:xiǎonánhái"),
        correctAnswer = "这个,调皮。",
        audioToSpeak = "这个小男孩很调皮。"
    ),
    Exercise(
        id = "u120_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "球滚到桌子下面。",
        targetPinyin = "Qiú gǔn dào zhuōzi xiàmiàn.",
        targetTranslation = "Bola berguling ke bawah meja.",
        sentenceWithBlank = "____ 滚 到 桌子 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("球:Qiú", "下面。:xiàmiàn.", "桌子:zhuōzi", "到:dào"),
        correctAnswer = "球,下面。",
        audioToSpeak = "球滚到桌子下面。"
    ),
    Exercise(
        id = "u120_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "搜",
        targetPinyin = "sōu",
        targetTranslation = "Mencari",
        correctAnswer = "Mencari",
        audioToSpeak = "搜",
        pictureOptions = listOf(
            PictureOption("u120_s7_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u120_s7_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u120_s7_p1_opt1_1", "Mencari", "", R.drawable.art_edu_study, true),
            PictureOption("u120_s7_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u120_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "滚",
        targetPinyin = "gǔn",
        targetTranslation = "Berguling",
        correctAnswer = "Berguling",
        audioToSpeak = "滚",
        pictureOptions = listOf(
            PictureOption("u120_s7_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u120_s7_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u120_s7_p1_opt2_1", "Berguling", "", R.drawable.art_edu_school, true),
            PictureOption("u120_s7_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u120_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "调皮",
        targetPinyin = "tiáopí",
        targetTranslation = "Nakal / usil",
        correctAnswer = "Nakal / usil",
        audioToSpeak = "调皮",
        pictureOptions = listOf(
            PictureOption("u120_s7_p1_q3_pc1_opt3", "Nakal / usil", "", R.drawable.art_child_boy, true),
            PictureOption("u120_s7_p1_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u120_s7_p1_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u120_s7_p1_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u120_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u120_s7_p1_m3_1", "搜", "sōu", "Mencari"),
            MatchPairItem("u120_s7_p1_m3_2", "滚", "gǔn", "Berguling"),
            MatchPairItem("u120_s7_p1_m3_3", "调皮", "tiáopí", "Nakal / usil")
        )
    ),

    Exercise(
        id = "u120_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mencari",
        sentenceWithBlank = "搜 (________)",
        targetHanzi = "搜",
        targetPinyin = "sōu",
        correctAnswer = "sou",
        keyboardKeys = listOf("s", "o", "u", "a", "e", "i", "n", "g", "h", "t", "l", "m"),
        audioToSpeak = "搜"
    ),

    Exercise(
        id = "u120_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berguling",
        sentenceWithBlank = "滚 (________)",
        targetHanzi = "滚",
        targetPinyin = "gǔn",
        correctAnswer = "gun",
        keyboardKeys = listOf("g", "u", "n", "a", "e", "i", "o", "h", "s", "t", "l", "m"),
        audioToSpeak = "滚"
    ),

    Exercise(
        id = "u120_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 小男孩 很 调皮。",
        targetPinyin = "Zhège xiǎonánhái hěn tiáopí.",
        targetTranslation = "Anak laki-laki kecil ini sangat nakal.",
        correctAnswer = "Anak laki-laki kecil ini sangat nakal.",
        audioToSpeak = "这个小男孩很调皮。",
        options = listOf(
            "Anak laki-laki kecil ini sangat nakal.",
            "Seberapa besar luas taman ini?",
            "Kakek bisa menulis menggunakan kuas kaligrafi.",
            "Tolong pinjami saya sebuah penghapus."
        )
    ),

    Exercise(
        id = "u120_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "球 滚 到 桌子 下面。",
        targetPinyin = "Qiú gǔn dào zhuōzi xiàmiàn.",
        targetTranslation = "Bola berguling ke bawah meja.",
        correctAnswer = "Bola berguling ke bawah meja.",
        illustrationRes = 0,
        audioToSpeak = "球滚到桌子下面。",
        options = listOf(
            "Bola berguling ke bawah meja.",
            "Asalkan berusaha pasti bisa mengatasi masalah ini.",
            "Anak laki-laki kecil ini sangat nakal.",
            "Kamu bisa mencari kata ini di internet."
        )
    ),

    Exercise(
        id = "u120_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Anak laki-laki kecil ini sangat nakal.",
        targetHanzi = "这个 小男孩 很 调皮。",
        targetPinyin = "Zhège xiǎonánhái hěn tiáopí.",
        wordChips = listOf("这个:Zhège", "很:hěn", "调皮。:tiáopí.", "小男孩:xiǎonánhái"),
        correctAnswer = "这个,小男孩,很,调皮。",
        illustrationRes = 0,
        audioToSpeak = "这个小男孩很调皮。"
    ),

    Exercise(
        id = "u120_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bola berguling ke bawah meja.",
        targetHanzi = "球 滚 到 桌子 下面。",
        targetPinyin = "Qiú gǔn dào zhuōzi xiàmiàn.",
        wordChips = listOf("桌子:zhuōzi", "球:Qiú", "到:dào", "滚:gǔn", "下面。:xiàmiàn."),
        correctAnswer = "球,滚,到,桌子,下面。",
        audioToSpeak = "球滚到桌子下面。"
    )
)

val bab120Stage7Part2Exercises = listOf(
    Exercise(
        id = "u120_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "滚",
        targetPinyin = "gǔn",
        targetTranslation = "Berguling",
        correctAnswer = "Berguling",
        audioToSpeak = "滚",
        pictureOptions = listOf(
            PictureOption("u120_s7_p2_opt1_1", "Berguling", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u120_s7_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u120_s7_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u120_s7_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u120_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "调皮",
        targetPinyin = "tiáopí",
        targetTranslation = "Nakal / usil",
        correctAnswer = "Nakal / usil",
        audioToSpeak = "调皮",
        pictureOptions = listOf(
            PictureOption("u120_s7_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u120_s7_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u120_s7_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u120_s7_p2_opt2_1", "Nakal / usil", "", R.drawable.art_child_boy, true)
        )
    ),

    Exercise(
        id = "u120_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "搜",
        targetPinyin = "sōu",
        targetTranslation = "Mencari",
        correctAnswer = "Mencari",
        audioToSpeak = "搜",
        pictureOptions = listOf(
            PictureOption("u120_s7_p2_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u120_s7_p2_q3_pc1_opt4", "Mencari", "", R.drawable.art_edu_study, true),
            PictureOption("u120_s7_p2_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u120_s7_p2_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u120_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u120_s7_p2_m3_1", "搜", "sōu", "Mencari"),
            MatchPairItem("u120_s7_p2_m3_2", "滚", "gǔn", "Berguling"),
            MatchPairItem("u120_s7_p2_m3_3", "调皮", "tiáopí", "Nakal / usil")
        )
    ),

    Exercise(
        id = "u120_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berguling",
        sentenceWithBlank = "滚 (________)",
        targetHanzi = "滚",
        targetPinyin = "gǔn",
        correctAnswer = "gun",
        keyboardKeys = listOf("g", "u", "n", "a", "e", "i", "o", "h", "s", "t", "l", "m"),
        audioToSpeak = "滚"
    ),

    Exercise(
        id = "u120_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Nakal / usil",
        sentenceWithBlank = "调皮 (________)",
        targetHanzi = "调皮",
        targetPinyin = "tiáopí",
        correctAnswer = "tiaopi",
        keyboardKeys = listOf("t", "i", "a", "o", "p", "e", "u", "n", "g", "h", "s", "l"),
        audioToSpeak = "调皮"
    ),

    Exercise(
        id = "u120_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你可以 在 网上 搜 这个 词。",
        targetPinyin = "Nǐkěyǐ zài wǎngshàng sōu zhège cí.",
        targetTranslation = "Kamu bisa mencari kata ini di internet.",
        correctAnswer = "Kamu bisa mencari kata ini di internet.",
        audioToSpeak = "你可以在网上搜这个词。",
        options = listOf(
            "Kamu bisa mencari kata ini di internet.",
            "Kakek bisa menulis menggunakan kuas kaligrafi.",
            "Tolong pinjami saya sebuah penghapus.",
            "Dia adalah sekretaris baru manajer kami."
        )
    ),

    Exercise(
        id = "u120_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "小 狗 在 草地上 开心地 滚。",
        targetPinyin = "Xiǎo gǒu zài cǎodìshàng kāixīnde gǔn.",
        targetTranslation = "Anjing kecil berguling dengan gembira di atas rumput.",
        correctAnswer = "Anjing kecil berguling dengan gembira di atas rumput.",
        illustrationRes = 0,
        audioToSpeak = "小狗在草地上开心地滚。",
        options = listOf(
            "Anjing kecil berguling dengan gembira di atas rumput.",
            "Anak laki-laki kecil ini sangat nakal.",
            "Bola berguling ke bawah meja.",
            "Kamu bisa mencari kata ini di internet."
        )
    ),

    Exercise(
        id = "u120_s7_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kamu bisa mencari kata ini di internet.",
        targetHanzi = "你可以 在 网上 搜 这个 词。",
        targetPinyin = "Nǐkěyǐ zài wǎngshàng sōu zhège cí.",
        wordChips = listOf("你可以:Nǐkěyǐ", "搜:sōu", "这个:zhège", "网上:wǎngshàng", "词。:cí.", "在:zài"),
        correctAnswer = "你可以,在,网上,搜,这个,词。",
        illustrationRes = 0,
        audioToSpeak = "你可以在网上搜这个词。"
    ),

    Exercise(
        id = "u120_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Anjing kecil berguling dengan gembira di atas rumput.",
        targetHanzi = "小 狗 在 草地上 开心地 滚。",
        targetPinyin = "Xiǎo gǒu zài cǎodìshàng kāixīnde gǔn.",
        wordChips = listOf("草地上:cǎodìshàng", "在:zài", "小:Xiǎo", "开心地:kāixīnde", "狗:gǒu", "滚。:gǔn."),
        correctAnswer = "小,狗,在,草地上,开心地,滚。",
        audioToSpeak = "小狗在草地上开心地滚。"
    )
)
