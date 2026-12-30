package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab137Stage7Part1Exercises = listOf(
    Exercise(
        id = "u137_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "手机电池没电了。",
        targetPinyin = "Shǒujī diànchí méidiàn le.",
        targetTranslation = "Baterai ponsel habis.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("手机:Shǒujī", "了。:le.", "电池:diànchí", "没电:méidiàn"),
        correctAnswer = "手机,电池,没电,了。",
        audioToSpeak = "手机电池没电了。"
    ),
    Exercise(
        id = "u137_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我有电子版。",
        targetPinyin = "Wǒ yǒu diànzǐbǎn.",
        targetTranslation = "Saya punya versi elektroniknya.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我:Wǒ", "有:yǒu", "电子版。:diànzǐbǎn."),
        correctAnswer = "我,有,电子版。",
        audioToSpeak = "我有电子版。"
    ),
    Exercise(
        id = "u137_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "手机电池没电了。",
        targetPinyin = "Shǒujī diànchí méidiàn le.",
        targetTranslation = "Baterai ponsel habis.",
        sentenceWithBlank = "____ 电池 没电 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("手机:Shǒujī", "了。:le.", "电池:diànchí", "没电:méidiàn"),
        correctAnswer = "手机,了。",
        audioToSpeak = "手机电池没电了。"
    ),
    Exercise(
        id = "u137_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我有电子版。",
        targetPinyin = "Wǒ yǒu diànzǐbǎn.",
        targetTranslation = "Saya punya versi elektroniknya.",
        sentenceWithBlank = "____ 有 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "电子版。:diànzǐbǎn.", "有:yǒu", "手机:Shǒujī"),
        correctAnswer = "我,电子版。",
        audioToSpeak = "我有电子版。"
    ),
    Exercise(
        id = "u137_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电池",
        targetPinyin = "diànchí",
        targetTranslation = "baterai",
        correctAnswer = "baterai",
        audioToSpeak = "电池",
        pictureOptions = listOf(
            PictureOption("u137_s7_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u137_s7_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u137_s7_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u137_s7_p1_opt1_1", "baterai", "", R.drawable.art_digi_internet, true)
        )
    ),

    Exercise(
        id = "u137_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电子版",
        targetPinyin = "diànzǐbǎn",
        targetTranslation = "versi elektronik",
        correctAnswer = "versi elektronik",
        audioToSpeak = "电子版",
        pictureOptions = listOf(
            PictureOption("u137_s7_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u137_s7_p1_opt2_1", "versi elektronik", "", R.drawable.art_weather_sunny, true),
            PictureOption("u137_s7_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u137_s7_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u137_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u137_s7_p1_m3_1", "电池", "diànchí", "baterai"),
            MatchPairItem("u137_s7_p1_m3_2", "电子版", "diànzǐbǎn", "versi elektronik")
        )
    ),

    Exercise(
        id = "u137_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "baterai",
        sentenceWithBlank = "电池 (________)",
        targetHanzi = "电池",
        targetPinyin = "diànchí",
        correctAnswer = "dianchi",
        keyboardKeys = listOf("d", "i", "a", "n", "c", "h", "e", "o", "u", "g", "s", "t"),
        audioToSpeak = "电池"
    ),

    Exercise(
        id = "u137_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "versi elektronik",
        sentenceWithBlank = "电子版 (________)",
        targetHanzi = "电子版",
        targetPinyin = "diànzǐbǎn",
        correctAnswer = "dianziban",
        keyboardKeys = listOf("d", "i", "a", "n", "z", "b", "e", "o", "u", "g", "h", "s"),
        audioToSpeak = "电子版"
    ),

    Exercise(
        id = "u137_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "手机 电池 没电 了。",
        targetPinyin = "Shǒujī diànchí méidiàn le.",
        targetTranslation = "Baterai ponsel habis.",
        correctAnswer = "Baterai ponsel habis.",
        audioToSpeak = "手机电池没电了。",
        options = listOf(
            "Baterai ponsel habis.",
            "Di sekeliling sekolah ditanam banyak pohon.",
            "Silakan menunggu di sini.",
            "Bagaimana cuaca besok?"
        )
    ),

    Exercise(
        id = "u137_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 有 电子版。",
        targetPinyin = "Wǒ yǒu diànzǐbǎn.",
        targetTranslation = "Saya punya versi elektroniknya.",
        correctAnswer = "Saya punya versi elektroniknya.",
        illustrationRes = 0,
        audioToSpeak = "我有电子版。",
        options = listOf(
            "Saya punya versi elektroniknya.",
            "Dia menghadapi setiap hari dengan senyuman.",
            "Baterai ponsel habis.",
            "Tolong bantu saya beli baterai baru."
        )
    ),

    Exercise(
        id = "u137_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Baterai ponsel habis.",
        targetHanzi = "手机 电池 没电 了。",
        targetPinyin = "Shǒujī diànchí méidiàn le.",
        wordChips = listOf("手机:Shǒujī", "了。:le.", "电池:diànchí", "没电:méidiàn"),
        correctAnswer = "手机,电池,没电,了。",
        illustrationRes = 0,
        audioToSpeak = "手机电池没电了。"
    ),

    Exercise(
        id = "u137_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya punya versi elektroniknya.",
        targetHanzi = "我 有 电子版。",
        targetPinyin = "Wǒ yǒu diànzǐbǎn.",
        wordChips = listOf("我:Wǒ", "有:yǒu", "电子版。:diànzǐbǎn."),
        correctAnswer = "我,有,电子版。",
        audioToSpeak = "我有电子版。"
    )
)

val bab137Stage7Part2Exercises = listOf(
    Exercise(
        id = "u137_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电子版",
        targetPinyin = "diànzǐbǎn",
        targetTranslation = "versi elektronik",
        correctAnswer = "versi elektronik",
        audioToSpeak = "电子版",
        pictureOptions = listOf(
            PictureOption("u137_s7_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u137_s7_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u137_s7_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u137_s7_p2_opt1_1", "versi elektronik", "", R.drawable.art_weather_sunny, true)
        )
    ),

    Exercise(
        id = "u137_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电池",
        targetPinyin = "diànchí",
        targetTranslation = "baterai",
        correctAnswer = "baterai",
        audioToSpeak = "电池",
        pictureOptions = listOf(
            PictureOption("u137_s7_p2_q2_pc1_opt3", "baterai", "", R.drawable.art_digi_internet, true),
            PictureOption("u137_s7_p2_q2_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u137_s7_p2_q2_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u137_s7_p2_q2_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u137_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u137_s7_p2_m2_1", "电池", "diànchí", "baterai"),
            MatchPairItem("u137_s7_p2_m2_2", "电子版", "diànzǐbǎn", "versi elektronik")
        )
    ),

    Exercise(
        id = "u137_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "versi elektronik",
        sentenceWithBlank = "电子版 (________)",
        targetHanzi = "电子版",
        targetPinyin = "diànzǐbǎn",
        correctAnswer = "dianziban",
        keyboardKeys = listOf("d", "i", "a", "n", "z", "b", "e", "o", "u", "g", "h", "s"),
        audioToSpeak = "电子版"
    ),

    Exercise(
        id = "u137_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 帮 我 买 新 电池。",
        targetPinyin = "Qǐng bāng wǒ mǎi xīn diànchí.",
        targetTranslation = "Tolong bantu saya beli baterai baru.",
        correctAnswer = "Tolong bantu saya beli baterai baru.",
        audioToSpeak = "请帮我买新电池。",
        options = listOf(
            "Tolong bantu saya beli baterai baru.",
            "Silakan menunggu di sini.",
            "Bagaimana cuaca besok?",
            "Pekerjaan kuartal ini sangat sibuk."
        )
    ),

    Exercise(
        id = "u137_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这本 书 的 电子版 很 方便。",
        targetPinyin = "Zhèběn shū de diànzǐbǎn hěn fāngbiàn.",
        targetTranslation = "Versi elektronik buku ini sangat praktis.",
        correctAnswer = "Versi elektronik buku ini sangat praktis.",
        illustrationRes = 0,
        audioToSpeak = "这本书的电子版很方便。",
        options = listOf(
            "Versi elektronik buku ini sangat praktis.",
            "Baterai ponsel habis.",
            "Saya punya versi elektroniknya.",
            "Tolong bantu saya beli baterai baru."
        )
    ),

    Exercise(
        id = "u137_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong bantu saya beli baterai baru.",
        targetHanzi = "请 帮 我 买 新 电池。",
        targetPinyin = "Qǐng bāng wǒ mǎi xīn diànchí.",
        wordChips = listOf("请:Qǐng", "新:xīn", "我:wǒ", "电池。:diànchí.", "帮:bāng", "买:mǎi"),
        correctAnswer = "请,帮,我,买,新,电池。",
        illustrationRes = 0,
        audioToSpeak = "请帮我买新电池。"
    ),

    Exercise(
        id = "u137_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Versi elektronik buku ini sangat praktis.",
        targetHanzi = "这本 书 的 电子版 很 方便。",
        targetPinyin = "Zhèběn shū de diànzǐbǎn hěn fāngbiàn.",
        wordChips = listOf("电子版:diànzǐbǎn", "这本:Zhèběn", "方便。:fāngbiàn.", "的:de", "很:hěn", "书:shū"),
        correctAnswer = "这本,书,的,电子版,很,方便。",
        audioToSpeak = "这本书的电子版很方便。"
    )
)
