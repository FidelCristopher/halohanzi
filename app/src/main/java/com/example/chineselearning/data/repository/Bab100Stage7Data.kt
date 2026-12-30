package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab100Stage7Part1Exercises = listOf(
    Exercise(
        id = "u100_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "那里有一棵树。",
        targetPinyin = "Nàlǐ yǒu yì kē shù.",
        targetTranslation = "Di sana ada sebatang pohon.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("有:yǒu", "一:yì", "那里:Nàlǐ", "棵:kē", "树。:shù."),
        correctAnswer = "那里,有,一,棵,树。",
        audioToSpeak = "那里有一棵树。"
    ),
    Exercise(
        id = "u100_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "会议将明天开始。",
        targetPinyin = "Huìyì jiāng míngtiān kāishǐ.",
        targetTranslation = "Rapat akan dimulai besok.",
        dialogueSpeakerText = "请问，是什么时候？",
        dialogueSpeakerPinyin = "Qǐngwèn, shì shénme shíhou?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("将:jiāng", "开始。:kāishǐ.", "明天:míngtiān", "会议:Huìyì"),
        correctAnswer = "会议,将,明天,开始。",
        audioToSpeak = "会议将明天开始。"
    ),
    Exercise(
        id = "u100_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "那里有一棵树。",
        targetPinyin = "Nàlǐ yǒu yì kē shù.",
        targetTranslation = "Di sana ada sebatang pohon.",
        sentenceWithBlank = "____ 有 一 棵 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("那里:Nàlǐ", "树。:shù.", "有:yǒu", "一:yì"),
        correctAnswer = "那里,树。",
        audioToSpeak = "那里有一棵树。"
    ),
    Exercise(
        id = "u100_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "会议将明天开始。",
        targetPinyin = "Huìyì jiāng míngtiān kāishǐ.",
        targetTranslation = "Rapat akan dimulai besok.",
        sentenceWithBlank = "____ 将 明天 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("会议:Huìyì", "开始。:kāishǐ.", "将:jiāng", "明天:míngtiān"),
        correctAnswer = "会议,开始。",
        audioToSpeak = "会议将明天开始。"
    ),
    Exercise(
        id = "u100_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "将",
        targetPinyin = "jiāng",
        targetTranslation = "Akan / dengan",
        correctAnswer = "Akan / dengan",
        audioToSpeak = "将",
        pictureOptions = listOf(
            PictureOption("u100_s7_p1_opt1_1", "Akan / dengan", "", R.drawable.art_gram_future, true),
            PictureOption("u100_s7_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u100_s7_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u100_s7_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u100_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "棵",
        targetPinyin = "kē",
        targetTranslation = "Satuan pohon / tanaman",
        correctAnswer = "Satuan pohon / tanaman",
        audioToSpeak = "棵",
        pictureOptions = listOf(
            PictureOption("u100_s7_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u100_s7_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u100_s7_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u100_s7_p1_opt2_1", "Satuan pohon / tanaman", "", R.drawable.art_nature_flower, true)
        )
    ),

    Exercise(
        id = "u100_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u100_s7_p1_m3_1", "将", "jiāng", "Akan / dengan"),
            MatchPairItem("u100_s7_p1_m3_2", "棵", "kē", "Satuan pohon / tanaman")
        )
    ),

    Exercise(
        id = "u100_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Akan / dengan",
        sentenceWithBlank = "将 (________)",
        targetHanzi = "将",
        targetPinyin = "jiāng",
        correctAnswer = "jiang",
        keyboardKeys = listOf("j", "i", "a", "n", "g", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "将"
    ),

    Exercise(
        id = "u100_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Satuan pohon / tanaman",
        sentenceWithBlank = "棵 (________)",
        targetHanzi = "棵",
        targetPinyin = "kē",
        correctAnswer = "ke",
        keyboardKeys = listOf("k", "e", "a", "i", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "棵"
    ),

    Exercise(
        id = "u100_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "那里 有 一 棵 树。",
        targetPinyin = "Nàlǐ yǒu yì kē shù.",
        targetTranslation = "Di sana ada sebatang pohon.",
        correctAnswer = "Di sana ada sebatang pohon.",
        audioToSpeak = "那里有一棵树。",
        options = listOf(
            "Di sana ada sebatang pohon.",
            "Tas sekolah terlalu berat, aku bantu ya.",
            "Aku membeli apel dan buah-buahan lain.",
            "Silakan cari orang yang lain."
        )
    ),

    Exercise(
        id = "u100_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "会议 将 明天 开始。",
        targetPinyin = "Huìyì jiāng míngtiān kāishǐ.",
        targetTranslation = "Rapat akan dimulai besok.",
        correctAnswer = "Rapat akan dimulai besok.",
        illustrationRes = 0,
        audioToSpeak = "会议将明天开始。",
        options = listOf(
            "Rapat akan dimulai besok.",
            "Sebelum ujian harus belajar mengulang dengan baik.",
            "Di sana ada sebatang pohon.",
            "Di depan gerbang sekolah ada tiga pohon besar."
        )
    ),

    Exercise(
        id = "u100_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di sana ada sebatang pohon.",
        targetHanzi = "那里 有 一 棵 树。",
        targetPinyin = "Nàlǐ yǒu yì kē shù.",
        wordChips = listOf("有:yǒu", "一:yì", "那里:Nàlǐ", "棵:kē", "树。:shù."),
        correctAnswer = "那里,有,一,棵,树。",
        illustrationRes = 0,
        audioToSpeak = "那里有一棵树。"
    ),

    Exercise(
        id = "u100_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Rapat akan dimulai besok.",
        targetHanzi = "会议 将 明天 开始。",
        targetPinyin = "Huìyì jiāng míngtiān kāishǐ.",
        wordChips = listOf("将:jiāng", "开始。:kāishǐ.", "明天:míngtiān", "会议:Huìyì"),
        correctAnswer = "会议,将,明天,开始。",
        audioToSpeak = "会议将明天开始。"
    )
)

val bab100Stage7Part2Exercises = listOf(
    Exercise(
        id = "u100_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "棵",
        targetPinyin = "kē",
        targetTranslation = "Satuan pohon / tanaman",
        correctAnswer = "Satuan pohon / tanaman",
        audioToSpeak = "棵",
        pictureOptions = listOf(
            PictureOption("u100_s7_p2_opt1_1", "Satuan pohon / tanaman", "", R.drawable.art_nature_flower, true),
            PictureOption("u100_s7_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u100_s7_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u100_s7_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u100_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "将",
        targetPinyin = "jiāng",
        targetTranslation = "Akan / dengan",
        correctAnswer = "Akan / dengan",
        audioToSpeak = "将",
        pictureOptions = listOf(
            PictureOption("u100_s7_p2_q2_pc1_opt2", "Akan / dengan", "", R.drawable.art_gram_future, true),
            PictureOption("u100_s7_p2_q2_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u100_s7_p2_q2_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u100_s7_p2_q2_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u100_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u100_s7_p2_m2_1", "将", "jiāng", "Akan / dengan"),
            MatchPairItem("u100_s7_p2_m2_2", "棵", "kē", "Satuan pohon / tanaman")
        )
    ),

    Exercise(
        id = "u100_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Satuan pohon / tanaman",
        sentenceWithBlank = "棵 (________)",
        targetHanzi = "棵",
        targetPinyin = "kē",
        correctAnswer = "ke",
        keyboardKeys = listOf("k", "e", "a", "i", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "棵"
    ),

    Exercise(
        id = "u100_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "学校 门口 有 三 棵 大树。",
        targetPinyin = "Xuéxiào ménkǒu yǒu sān kē dàshù.",
        targetTranslation = "Di depan gerbang sekolah ada tiga pohon besar.",
        correctAnswer = "Di depan gerbang sekolah ada tiga pohon besar.",
        audioToSpeak = "学校门口有三棵大树。",
        options = listOf(
            "Di depan gerbang sekolah ada tiga pohon besar.",
            "Aku membeli apel dan buah-buahan lain.",
            "Silakan cari orang yang lain.",
            "Pertama harus aman, kedua harus cepat."
        )
    ),

    Exercise(
        id = "u100_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 将 书 放 在 桌上。",
        targetPinyin = "Tā jiāng shū fàng zài zhuōshàng.",
        targetTranslation = "Dia meletakkan buku di atas meja.",
        correctAnswer = "Dia meletakkan buku di atas meja.",
        illustrationRes = 0,
        audioToSpeak = "他将书放在桌上。",
        options = listOf(
            "Dia meletakkan buku di atas meja.",
            "Di sana ada sebatang pohon.",
            "Rapat akan dimulai besok.",
            "Di depan gerbang sekolah ada tiga pohon besar."
        )
    ),

    Exercise(
        id = "u100_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di depan gerbang sekolah ada tiga pohon besar.",
        targetHanzi = "学校 门口 有 三 棵 大树。",
        targetPinyin = "Xuéxiào ménkǒu yǒu sān kē dàshù.",
        wordChips = listOf("三:sān", "学校:Xuéxiào", "棵:kē", "有:yǒu", "大树。:dàshù.", "门口:ménkǒu"),
        correctAnswer = "学校,门口,有,三,棵,大树。",
        illustrationRes = 0,
        audioToSpeak = "学校门口有三棵大树。"
    ),

    Exercise(
        id = "u100_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia meletakkan buku di atas meja.",
        targetHanzi = "他 将 书 放 在 桌上。",
        targetPinyin = "Tā jiāng shū fàng zài zhuōshàng.",
        wordChips = listOf("桌上。:zhuōshàng.", "放:fàng", "在:zài", "书:shū", "他:Tā", "将:jiāng"),
        correctAnswer = "他,将,书,放,在,桌上。",
        audioToSpeak = "他将书放在桌上。"
    )
)
