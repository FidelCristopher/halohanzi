package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab95Stage2Part1Exercises = listOf(
    Exercise(
        id = "u95_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "奶奶喜欢种花。",
        targetPinyin = "Nǎinai xǐhuan zhòng huā.",
        targetTranslation = "Nenek suka menanam bunga.",
        dialogueSpeakerText = "我也很喜欢！",
        dialogueSpeakerPinyin = "Wǒ yě hěn xǐhuan!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("喜欢:xǐhuan", "种:zhòng", "奶奶:Nǎinai", "花。:huā."),
        correctAnswer = "奶奶,喜欢,种,花。",
        audioToSpeak = "奶奶喜欢种花。"
    ),
    Exercise(
        id = "u95_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "桌子上有鲜花。",
        targetPinyin = "Zhuōzi shàng yǒu xiānhuā.",
        targetTranslation = "Di atas meja ada bunga segar.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("上:shàng", "有:yǒu", "桌子:Zhuōzi", "鲜花。:xiānhuā."),
        correctAnswer = "桌子,上,有,鲜花。",
        audioToSpeak = "桌子上有鲜花。"
    ),
    Exercise(
        id = "u95_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "奶奶喜欢种花。",
        targetPinyin = "Nǎinai xǐhuan zhòng huā.",
        targetTranslation = "Nenek suka menanam bunga.",
        sentenceWithBlank = "____ 喜欢 种 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("奶奶:Nǎinai", "花。:huā.", "喜欢:xǐhuan", "种:zhòng"),
        correctAnswer = "奶奶,花。",
        audioToSpeak = "奶奶喜欢种花。"
    ),
    Exercise(
        id = "u95_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "桌子上有鲜花。",
        targetPinyin = "Zhuōzi shàng yǒu xiānhuā.",
        targetTranslation = "Di atas meja ada bunga segar.",
        sentenceWithBlank = "____ 上 有 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("桌子:Zhuōzi", "鲜花。:xiānhuā.", "上:shàng", "有:yǒu"),
        correctAnswer = "桌子,鲜花。",
        audioToSpeak = "桌子上有鲜花。"
    ),
    Exercise(
        id = "u95_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "植物",
        targetPinyin = "zhíwù",
        targetTranslation = "Tumbuhan / tanaman",
        correctAnswer = "Tumbuhan / tanaman",
        audioToSpeak = "植物",
        pictureOptions = listOf(
            PictureOption("u95_s2_p1_opt1_1", "Tumbuhan / tanaman", "", R.drawable.art_nature_flower, true),
            PictureOption("u95_s2_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u95_s2_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u95_s2_p1_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u95_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "种",
        targetPinyin = "zhòng",
        targetTranslation = "Menanam",
        correctAnswer = "Menanam",
        audioToSpeak = "种",
        pictureOptions = listOf(
            PictureOption("u95_s2_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u95_s2_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u95_s2_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u95_s2_p1_opt2_1", "Menanam", "", R.drawable.art_nature_flower, true)
        )
    ),

    Exercise(
        id = "u95_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "鲜花",
        targetPinyin = "xiānhuā",
        targetTranslation = "Bunga segar",
        correctAnswer = "Bunga segar",
        audioToSpeak = "鲜花",
        pictureOptions = listOf(
            PictureOption("u95_s2_p1_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u95_s2_p1_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u95_s2_p1_q3_pc1_opt2", "Bunga segar", "", R.drawable.art_nature_flower, true),
            PictureOption("u95_s2_p1_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u95_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u95_s2_p1_m3_1", "植物", "zhíwù", "Tumbuhan / tanaman"),
            MatchPairItem("u95_s2_p1_m3_2", "种", "zhòng", "Menanam"),
            MatchPairItem("u95_s2_p1_m3_3", "鲜花", "xiānhuā", "Bunga segar")
        )
    ),

    Exercise(
        id = "u95_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tumbuhan / tanaman",
        sentenceWithBlank = "植物 (________)",
        targetHanzi = "植物",
        targetPinyin = "zhíwù",
        correctAnswer = "zhiwu",
        keyboardKeys = listOf("z", "h", "i", "w", "u", "a", "e", "o", "n", "g", "s", "t"),
        audioToSpeak = "植物"
    ),

    Exercise(
        id = "u95_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menanam",
        sentenceWithBlank = "种 (________)",
        targetHanzi = "种",
        targetPinyin = "zhòng",
        correctAnswer = "zhong",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "a", "e", "i", "u", "s", "t", "l"),
        audioToSpeak = "种"
    ),

    Exercise(
        id = "u95_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "奶奶 喜欢 种 花。",
        targetPinyin = "Nǎinai xǐhuan zhòng huā.",
        targetTranslation = "Nenek suka menanam bunga.",
        correctAnswer = "Nenek suka menanam bunga.",
        audioToSpeak = "奶奶喜欢种花。",
        options = listOf(
            "Nenek suka menanam bunga.",
            "Di dalam taman ada banyak tumbuhan hijau.",
            "Saya memberi ibu seikat bunga segar.",
            "Di musim gugur daun berubah menjadi kuning."
        )
    ),

    Exercise(
        id = "u95_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "桌子 上 有 鲜花。",
        targetPinyin = "Zhuōzi shàng yǒu xiānhuā.",
        targetTranslation = "Di atas meja ada bunga segar.",
        correctAnswer = "Di atas meja ada bunga segar.",
        illustrationRes = 0,
        audioToSpeak = "桌子上有鲜花。",
        options = listOf(
            "Di atas meja ada bunga segar.",
            "Ayah membeli daun teh baru.",
            "Di dalam hutan kecil udaranya sangat segar.",
            "Daun teh jenis ini sangat harum."
        )
    ),

    Exercise(
        id = "u95_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Nenek suka menanam bunga.",
        targetHanzi = "奶奶 喜欢 种 花。",
        targetPinyin = "Nǎinai xǐhuan zhòng huā.",
        wordChips = listOf("喜欢:xǐhuan", "种:zhòng", "奶奶:Nǎinai", "花。:huā."),
        correctAnswer = "奶奶,喜欢,种,花。",
        illustrationRes = 0,
        audioToSpeak = "奶奶喜欢种花。"
    ),

    Exercise(
        id = "u95_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di atas meja ada bunga segar.",
        targetHanzi = "桌子 上 有 鲜花。",
        targetPinyin = "Zhuōzi shàng yǒu xiānhuā.",
        wordChips = listOf("上:shàng", "有:yǒu", "桌子:Zhuōzi", "鲜花。:xiānhuā."),
        correctAnswer = "桌子,上,有,鲜花。",
        audioToSpeak = "桌子上有鲜花。"
    )
)

val bab95Stage2Part2Exercises = listOf(
    Exercise(
        id = "u95_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "种",
        targetPinyin = "zhòng",
        targetTranslation = "Menanam",
        correctAnswer = "Menanam",
        audioToSpeak = "种",
        pictureOptions = listOf(
            PictureOption("u95_s2_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u95_s2_p2_opt1_1", "Menanam", "", R.drawable.art_nature_flower, true),
            PictureOption("u95_s2_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u95_s2_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u95_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "鲜花",
        targetPinyin = "xiānhuā",
        targetTranslation = "Bunga segar",
        correctAnswer = "Bunga segar",
        audioToSpeak = "鲜花",
        pictureOptions = listOf(
            PictureOption("u95_s2_p2_opt2_1", "Bunga segar", "", R.drawable.art_nature_flower, true),
            PictureOption("u95_s2_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u95_s2_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u95_s2_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u95_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "植物",
        targetPinyin = "zhíwù",
        targetTranslation = "Tumbuhan / tanaman",
        correctAnswer = "Tumbuhan / tanaman",
        audioToSpeak = "植物",
        pictureOptions = listOf(
            PictureOption("u95_s2_p2_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u95_s2_p2_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u95_s2_p2_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u95_s2_p2_q3_pc1_opt1", "Tumbuhan / tanaman", "", R.drawable.art_nature_flower, true)
        )
    ),
    Exercise(
        id = "u95_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u95_s2_p2_m3_1", "植物", "zhíwù", "Tumbuhan / tanaman"),
            MatchPairItem("u95_s2_p2_m3_2", "种", "zhòng", "Menanam"),
            MatchPairItem("u95_s2_p2_m3_3", "鲜花", "xiānhuā", "Bunga segar")
        )
    ),

    Exercise(
        id = "u95_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menanam",
        sentenceWithBlank = "种 (________)",
        targetHanzi = "种",
        targetPinyin = "zhòng",
        correctAnswer = "zhong",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "a", "e", "i", "u", "s", "t", "l"),
        audioToSpeak = "种"
    ),

    Exercise(
        id = "u95_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bunga segar",
        sentenceWithBlank = "鲜花 (________)",
        targetHanzi = "鲜花",
        targetPinyin = "xiānhuā",
        correctAnswer = "xianhua",
        keyboardKeys = listOf("x", "i", "a", "n", "h", "u", "e", "o", "g", "s", "t", "l"),
        audioToSpeak = "鲜花"
    ),

    Exercise(
        id = "u95_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "公园 里 有 很多 绿色 植物。",
        targetPinyin = "Gōngyuán lǐ yǒu hěnduō lǜsè zhíwù.",
        targetTranslation = "Di dalam taman ada banyak tumbuhan hijau.",
        correctAnswer = "Di dalam taman ada banyak tumbuhan hijau.",
        audioToSpeak = "公园里有很多绿色植物。",
        options = listOf(
            "Di dalam taman ada banyak tumbuhan hijau.",
            "Saya memberi ibu seikat bunga segar.",
            "Di musim gugur daun berubah menjadi kuning.",
            "Ayah membeli daun teh baru."
        )
    ),

    Exercise(
        id = "u95_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 送 妈妈 一 束 鲜花。",
        targetPinyin = "Wǒ sòng māma yí shù xiānhuā.",
        targetTranslation = "Saya memberi ibu seikat bunga segar.",
        correctAnswer = "Saya memberi ibu seikat bunga segar.",
        illustrationRes = 0,
        audioToSpeak = "我送妈妈一束鲜花。",
        options = listOf(
            "Saya memberi ibu seikat bunga segar.",
            "Di dalam hutan kecil udaranya sangat segar.",
            "Daun teh jenis ini sangat harum.",
            "Di kebun binatang ada harimau."
        )
    ),

    Exercise(
        id = "u95_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di dalam taman ada banyak tumbuhan hijau.",
        targetHanzi = "公园 里 有 很多 绿色 植物。",
        targetPinyin = "Gōngyuán lǐ yǒu hěnduō lǜsè zhíwù.",
        wordChips = listOf("公园:Gōngyuán", "很多:hěnduō", "里:lǐ", "有:yǒu", "绿色:lǜsè", "植物。:zhíwù."),
        correctAnswer = "公园,里,有,很多,绿色,植物。",
        illustrationRes = 0,
        audioToSpeak = "公园里有很多绿色植物。"
    ),

    Exercise(
        id = "u95_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya memberi ibu seikat bunga segar.",
        targetHanzi = "我 送 妈妈 一 束 鲜花。",
        targetPinyin = "Wǒ sòng māma yí shù xiānhuā.",
        wordChips = listOf("妈妈:māma", "送:sòng", "我:Wǒ", "鲜花。:xiānhuā.", "一:yí", "束:shù"),
        correctAnswer = "我,送,妈妈,一,束,鲜花。",
        audioToSpeak = "我送妈妈一束鲜花。"
    )
)
