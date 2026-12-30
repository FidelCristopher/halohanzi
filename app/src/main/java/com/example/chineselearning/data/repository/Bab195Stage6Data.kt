package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab195Stage6Part1Exercises = listOf(
    Exercise(
        id = "u195_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "小猫舒服地睡在我怀里",
        targetPinyin = "Xiǎomāo shūfu de shuì zài wǒ huái lǐ",
        targetTranslation = "Anak kucing tidur nyaman di pelukanku.",
        dialogueSpeakerText = "姐姐怀孕了全家人都很高兴",
        dialogueSpeakerPinyin = "Jiějie huáiyùn le quánjiā rén dōu hěn gāoxìng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我:wǒ", "睡:shuì", "在:zài", "怀:huái", "舒服:shūfu", "小猫:Xiǎomāo", "地:de", "里:lǐ"),
        correctAnswer = "小猫,舒服,地,睡,在,我,怀,里",
        audioToSpeak = "小猫舒服地睡在我怀里"
    ),
    Exercise(
        id = "u195_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "姐姐怀孕了全家人都很高兴",
        targetPinyin = "Jiějie huáiyùn le quánjiā rén dōu hěn gāoxìng",
        targetTranslation = "Kakak perempuan hamil, seluruh keluarga sangat senang.",
        dialogueSpeakerText = "小猫舒服地睡在我怀里",
        dialogueSpeakerPinyin = "Xiǎomāo shūfu de shuì zài wǒ huái lǐ",
        dialogueBlankIsFirst = false,
        wordChips = listOf("了:le", "高兴:gāoxìng", "全家:quánjiā", "都:dōu", "怀孕:huáiyùn", "姐姐:Jiějie", "很:hěn", "人:rén"),
        correctAnswer = "姐姐,怀孕,了,全家,人,都,很,高兴",
        audioToSpeak = "姐姐怀孕了全家人都很高兴"
    ),
    Exercise(
        id = "u195_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "小猫舒服地睡在我怀里",
        targetPinyin = "Xiǎomāo shūfu de shuì zài wǒ huái lǐ",
        targetTranslation = "Anak kucing tidur nyaman di pelukanku.",
        sentenceWithBlank = "____ 舒服 地 睡 在 我 怀 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("小猫:Xiǎomāo", "里:lǐ", "我:wǒ", "睡:shuì"),
        correctAnswer = "小猫,里",
        audioToSpeak = "小猫舒服地睡在我怀里"
    ),
    Exercise(
        id = "u195_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "姐姐怀孕了全家人都很高兴",
        targetPinyin = "Jiějie huáiyùn le quánjiā rén dōu hěn gāoxìng",
        targetTranslation = "Kakak perempuan hamil, seluruh keluarga sangat senang.",
        sentenceWithBlank = "____ 怀孕 了 全家 人 都 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("姐姐:Jiějie", "高兴:gāoxìng", "了:le", "全家:quánjiā"),
        correctAnswer = "姐姐,高兴",
        audioToSpeak = "姐姐怀孕了全家人都很高兴"
    ),
    Exercise(
        id = "u195_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "怀",
        targetPinyin = "huái",
        targetTranslation = "pelukan",
        correctAnswer = "pelukan",
        audioToSpeak = "怀",
        pictureOptions = listOf(
            PictureOption("u195_s6_p1_opt1_1", "pelukan", "", R.drawable.art_rel_couple, true),
            PictureOption("u195_s6_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u195_s6_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u195_s6_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u195_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "怀孕",
        targetPinyin = "huáiyùn",
        targetTranslation = "hamil",
        correctAnswer = "hamil",
        audioToSpeak = "怀孕",
        pictureOptions = listOf(
            PictureOption("u195_s6_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u195_s6_p1_opt2_1", "hamil", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u195_s6_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u195_s6_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u195_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "捧",
        targetPinyin = "pěng",
        targetTranslation = "memegang dengan kedua tangan",
        correctAnswer = "memegang dengan kedua tangan",
        audioToSpeak = "捧",
        pictureOptions = listOf(
            PictureOption("u195_s6_p1_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u195_s6_p1_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u195_s6_p1_q3_pc1_opt2", "memegang dengan kedua tangan", "", R.drawable.art_tour_passport, true),
            PictureOption("u195_s6_p1_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u195_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u195_s6_p1_m3_1", "怀", "huái", "pelukan"),
            MatchPairItem("u195_s6_p1_m3_2", "怀孕", "huáiyùn", "hamil"),
            MatchPairItem("u195_s6_p1_m3_3", "捧", "pěng", "memegang dengan kedua tangan")
        )
    ),

    Exercise(
        id = "u195_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pelukan",
        sentenceWithBlank = "怀 (________)",
        targetHanzi = "怀",
        targetPinyin = "huái",
        correctAnswer = "huai",
        keyboardKeys = listOf("h", "u", "a", "i", "e", "o", "n", "g", "s", "t", "l", "m"),
        audioToSpeak = "怀"
    ),

    Exercise(
        id = "u195_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hamil",
        sentenceWithBlank = "怀孕 (________)",
        targetHanzi = "怀孕",
        targetPinyin = "huáiyùn",
        correctAnswer = "huaiyun",
        keyboardKeys = listOf("h", "u", "a", "i", "y", "n", "e", "o", "g", "s", "t", "l"),
        audioToSpeak = "怀孕"
    ),

    Exercise(
        id = "u195_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "小猫 舒服 地 睡 在 我 怀 里",
        targetPinyin = "Xiǎomāo shūfu de shuì zài wǒ huái lǐ",
        targetTranslation = "Anak kucing tidur nyaman di pelukanku.",
        correctAnswer = "Anak kucing tidur nyaman di pelukanku.",
        audioToSpeak = "小猫舒服地睡在我怀里",
        options = listOf(
            "Anak kucing tidur nyaman di pelukanku.",
            "Itu adalah kota kecil yang jauh namun indah.",
            "Beberapa tahun terakhir teknologi berkembang sangat pesat.",
            "Meski jaraknya jauh tapi hati kita bersama."
        )
    ),

    Exercise(
        id = "u195_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "姐姐 怀孕 了 全家 人 都 很 高兴",
        targetPinyin = "Jiějie huáiyùn le quánjiā rén dōu hěn gāoxìng",
        targetTranslation = "Kakak perempuan hamil, seluruh keluarga sangat senang.",
        correctAnswer = "Kakak perempuan hamil, seluruh keluarga sangat senang.",
        illustrationRes = 0,
        audioToSpeak = "姐姐怀孕了全家人都很高兴",
        options = listOf(
            "Kakak perempuan hamil, seluruh keluarga sangat senang.",
            "Anak kucing tidur nyaman di pelukanku.",
            "Di tangannya dia memegang seikat bunga segar.",
            "Kami berpamitan pada guru dengan hati penuh syukur."
        )
    ),

    Exercise(
        id = "u195_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Anak kucing tidur nyaman di pelukanku.",
        targetHanzi = "小猫 舒服 地 睡 在 我 怀 里",
        targetPinyin = "Xiǎomāo shūfu de shuì zài wǒ huái lǐ",
        wordChips = listOf("我:wǒ", "睡:shuì", "在:zài", "怀:huái", "舒服:shūfu", "小猫:Xiǎomāo", "地:de", "里:lǐ"),
        correctAnswer = "小猫,舒服,地,睡,在,我,怀,里",
        illustrationRes = 0,
        audioToSpeak = "小猫舒服地睡在我怀里"
    ),

    Exercise(
        id = "u195_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kakak perempuan hamil, seluruh keluarga sangat senang.",
        targetHanzi = "姐姐 怀孕 了 全家 人 都 很 高兴",
        targetPinyin = "Jiějie huáiyùn le quánjiā rén dōu hěn gāoxìng",
        wordChips = listOf("了:le", "高兴:gāoxìng", "全家:quánjiā", "都:dōu", "怀孕:huáiyùn", "姐姐:Jiějie", "很:hěn", "人:rén"),
        correctAnswer = "姐姐,怀孕,了,全家,人,都,很,高兴",
        audioToSpeak = "姐姐怀孕了全家人都很高兴"
    )
)

val bab195Stage6Part2Exercises = listOf(
    Exercise(
        id = "u195_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "怀孕",
        targetPinyin = "huáiyùn",
        targetTranslation = "hamil",
        correctAnswer = "hamil",
        audioToSpeak = "怀孕",
        pictureOptions = listOf(
            PictureOption("u195_s6_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u195_s6_p2_opt1_1", "hamil", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u195_s6_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u195_s6_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u195_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "捧",
        targetPinyin = "pěng",
        targetTranslation = "memegang dengan kedua tangan",
        correctAnswer = "memegang dengan kedua tangan",
        audioToSpeak = "捧",
        pictureOptions = listOf(
            PictureOption("u195_s6_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u195_s6_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u195_s6_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u195_s6_p2_opt2_1", "memegang dengan kedua tangan", "", R.drawable.art_tour_passport, true)
        )
    ),

    Exercise(
        id = "u195_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "怀",
        targetPinyin = "huái",
        targetTranslation = "pelukan",
        correctAnswer = "pelukan",
        audioToSpeak = "怀",
        pictureOptions = listOf(
            PictureOption("u195_s6_p2_q3_pc1_opt2", "pelukan", "", R.drawable.art_rel_couple, true),
            PictureOption("u195_s6_p2_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u195_s6_p2_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u195_s6_p2_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u195_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u195_s6_p2_m3_1", "怀", "huái", "pelukan"),
            MatchPairItem("u195_s6_p2_m3_2", "怀孕", "huáiyùn", "hamil"),
            MatchPairItem("u195_s6_p2_m3_3", "捧", "pěng", "memegang dengan kedua tangan")
        )
    ),

    Exercise(
        id = "u195_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hamil",
        sentenceWithBlank = "怀孕 (________)",
        targetHanzi = "怀孕",
        targetPinyin = "huáiyùn",
        correctAnswer = "huaiyun",
        keyboardKeys = listOf("h", "u", "a", "i", "y", "n", "e", "o", "g", "s", "t", "l"),
        audioToSpeak = "怀孕"
    ),

    Exercise(
        id = "u195_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memegang dengan kedua tangan",
        sentenceWithBlank = "捧 (________)",
        targetHanzi = "捧",
        targetPinyin = "pěng",
        correctAnswer = "peng",
        keyboardKeys = listOf("p", "e", "n", "g", "a", "i", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "捧"
    ),

    Exercise(
        id = "u195_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 手 里 捧 着 一 束 鲜花",
        targetPinyin = "Tā shǒu lǐ pěng zhe yí shù xiānhuā",
        targetTranslation = "Di tangannya dia memegang seikat bunga segar.",
        correctAnswer = "Di tangannya dia memegang seikat bunga segar.",
        audioToSpeak = "她手里捧着一束鲜花",
        options = listOf(
            "Di tangannya dia memegang seikat bunga segar.",
            "Beberapa tahun terakhir teknologi berkembang sangat pesat.",
            "Meski jaraknya jauh tapi hati kita bersama.",
            "Dengan susah payah akhirnya saya dapat tiket konser."
        )
    ),

    Exercise(
        id = "u195_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 怀 着 感激 的 心情 告别 老师",
        targetPinyin = "Wǒmen huái zhe gǎnjī de xīnqíng gàobié lǎoshī",
        targetTranslation = "Kami berpamitan pada guru dengan hati penuh syukur.",
        correctAnswer = "Kami berpamitan pada guru dengan hati penuh syukur.",
        illustrationRes = 0,
        audioToSpeak = "我们怀着感激的心情告别老师",
        options = listOf(
            "Kami berpamitan pada guru dengan hati penuh syukur.",
            "Kakak perempuan hamil, seluruh keluarga sangat senang.",
            "Di tangannya dia memegang seikat bunga segar.",
            "Di bus saya memberi tempat duduk pada seorang nenek."
        )
    ),

    Exercise(
        id = "u195_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di tangannya dia memegang seikat bunga segar.",
        targetHanzi = "她 手 里 捧 着 一 束 鲜花",
        targetPinyin = "Tā shǒu lǐ pěng zhe yí shù xiānhuā",
        wordChips = listOf("鲜花:xiānhuā", "她:Tā", "手:shǒu", "束:shù", "里:lǐ", "着:zhe", "捧:pěng", "一:yí"),
        correctAnswer = "她,手,里,捧,着,一,束,鲜花",
        illustrationRes = 0,
        audioToSpeak = "她手里捧着一束鲜花"
    ),

    Exercise(
        id = "u195_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami berpamitan pada guru dengan hati penuh syukur.",
        targetHanzi = "我们 怀 着 感激 的 心情 告别 老师",
        targetPinyin = "Wǒmen huái zhe gǎnjī de xīnqíng gàobié lǎoshī",
        wordChips = listOf("老师:lǎoshī", "心情:xīnqíng", "告别:gàobié", "的:de", "感激:gǎnjī", "着:zhe", "我们:Wǒmen", "怀:huái"),
        correctAnswer = "我们,怀,着,感激,的,心情,告别,老师",
        audioToSpeak = "我们怀着感激的心情告别老师"
    )
)
