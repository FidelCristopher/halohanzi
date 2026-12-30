package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab68Stage6Part1Exercises = listOf(
    Exercise(
        id = "u68_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你直接说吧。",
        targetPinyin = "Nǐ zhíjiē shuō ba.",
        targetTranslation = "Katakan saja langsung.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("说:shuō", "直接:zhíjiē", "吧。:ba.", "你:Nǐ"),
        correctAnswer = "你,直接,说,吧。",
        audioToSpeak = "你直接说吧。"
    ),
    Exercise(
        id = "u68_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我没任何问题。",
        targetPinyin = "Wǒ méi rènhé wèntí.",
        targetTranslation = "Saya tidak punya masalah apapun.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("问题。:wèntí.", "我:Wǒ", "任何:rènhé", "没:méi"),
        correctAnswer = "我,没,任何,问题。",
        audioToSpeak = "我没任何问题。"
    ),
    Exercise(
        id = "u68_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你直接说吧。",
        targetPinyin = "Nǐ zhíjiē shuō ba.",
        targetTranslation = "Katakan saja langsung.",
        sentenceWithBlank = "____ 直接 说 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "吧。:ba.", "说:shuō", "直接:zhíjiē"),
        correctAnswer = "你,吧。",
        audioToSpeak = "你直接说吧。"
    ),
    Exercise(
        id = "u68_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我没任何问题。",
        targetPinyin = "Wǒ méi rènhé wèntí.",
        targetTranslation = "Saya tidak punya masalah apapun.",
        sentenceWithBlank = "____ 没 任何 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "问题。:wèntí.", "任何:rènhé", "没:méi"),
        correctAnswer = "我,问题。",
        audioToSpeak = "我没任何问题。"
    ),
    Exercise(
        id = "u68_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "直接",
        targetPinyin = "zhíjiē",
        targetTranslation = "Langsung / lugas",
        correctAnswer = "Langsung / lugas",
        audioToSpeak = "直接",
        pictureOptions = listOf(
            PictureOption("u68_s6_p1_opt1_1", "Langsung / lugas", "", R.drawable.art_rel_care, true),
            PictureOption("u68_s6_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u68_s6_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u68_s6_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u68_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "指",
        targetPinyin = "zhǐ",
        targetTranslation = "Menunjuk / merujuk",
        correctAnswer = "Menunjuk / merujuk",
        audioToSpeak = "指",
        pictureOptions = listOf(
            PictureOption("u68_s6_p1_opt2_1", "Menunjuk / merujuk", "", R.drawable.art_rel_couple, true),
            PictureOption("u68_s6_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u68_s6_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u68_s6_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u68_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "任何",
        targetPinyin = "rènhé",
        targetTranslation = "Apapun / sebarang",
        correctAnswer = "Apapun / sebarang",
        audioToSpeak = "任何",
        pictureOptions = listOf(
            PictureOption("u68_s6_p1_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u68_s6_p1_q3_pc1_opt2", "Apapun / sebarang", "", R.drawable.art_log_question, true),
            PictureOption("u68_s6_p1_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u68_s6_p1_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u68_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u68_s6_p1_m3_1", "直接", "zhíjiē", "Langsung / lugas"),
            MatchPairItem("u68_s6_p1_m3_2", "指", "zhǐ", "Menunjuk / merujuk"),
            MatchPairItem("u68_s6_p1_m3_3", "任何", "rènhé", "Apapun / sebarang")
        )
    ),

    Exercise(
        id = "u68_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Langsung / lugas",
        sentenceWithBlank = "直接 (________)",
        targetHanzi = "直接",
        targetPinyin = "zhíjiē",
        correctAnswer = "zhijie",
        keyboardKeys = listOf("z", "h", "i", "j", "e", "a", "o", "u", "n", "g", "s", "t"),
        audioToSpeak = "直接"
    ),

    Exercise(
        id = "u68_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menunjuk / merujuk",
        sentenceWithBlank = "指 (________)",
        targetHanzi = "指",
        targetPinyin = "zhǐ",
        correctAnswer = "zhi",
        keyboardKeys = listOf("z", "h", "i", "a", "e", "o", "u", "n", "g", "s", "t", "l"),
        audioToSpeak = "指"
    ),

    Exercise(
        id = "u68_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 直接 说 吧。",
        targetPinyin = "Nǐ zhíjiē shuō ba.",
        targetTranslation = "Katakan saja langsung.",
        correctAnswer = "Katakan saja langsung.",
        audioToSpeak = "你直接说吧。",
        options = listOf(
            "Katakan saja langsung.",
            "Baca buku petunjuknya dulu ya.",
            "Saya sedang mencari data di komputer.",
            "Tolong periksa isi kontrak dengan teliti."
        )
    ),

    Exercise(
        id = "u68_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 没 任何 问题。",
        targetPinyin = "Wǒ méi rènhé wèntí.",
        targetTranslation = "Saya tidak punya masalah apapun.",
        correctAnswer = "Saya tidak punya masalah apapun.",
        illustrationRes = 0,
        audioToSpeak = "我没任何问题。",
        options = listOf(
            "Saya tidak punya masalah apapun.",
            "Katakan saja langsung.",
            "Dia menunjuk peta untuk memperlihatkannya padaku.",
            "Kamu bisa langsung ke kantor menemuinya."
        )
    ),

    Exercise(
        id = "u68_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Katakan saja langsung.",
        targetHanzi = "你 直接 说 吧。",
        targetPinyin = "Nǐ zhíjiē shuō ba.",
        wordChips = listOf("说:shuō", "直接:zhíjiē", "吧。:ba.", "你:Nǐ"),
        correctAnswer = "你,直接,说,吧。",
        illustrationRes = 0,
        audioToSpeak = "你直接说吧。"
    ),

    Exercise(
        id = "u68_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya tidak punya masalah apapun.",
        targetHanzi = "我 没 任何 问题。",
        targetPinyin = "Wǒ méi rènhé wèntí.",
        wordChips = listOf("问题。:wèntí.", "我:Wǒ", "任何:rènhé", "没:méi"),
        correctAnswer = "我,没,任何,问题。",
        audioToSpeak = "我没任何问题。"
    )
)

val bab68Stage6Part2Exercises = listOf(
    Exercise(
        id = "u68_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "指",
        targetPinyin = "zhǐ",
        targetTranslation = "Menunjuk / merujuk",
        correctAnswer = "Menunjuk / merujuk",
        audioToSpeak = "指",
        pictureOptions = listOf(
            PictureOption("u68_s6_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u68_s6_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u68_s6_p2_opt1_1", "Menunjuk / merujuk", "", R.drawable.art_med_healthy, true),
            PictureOption("u68_s6_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u68_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "任何",
        targetPinyin = "rènhé",
        targetTranslation = "Apapun / sebarang",
        correctAnswer = "Apapun / sebarang",
        audioToSpeak = "任何",
        pictureOptions = listOf(
            PictureOption("u68_s6_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u68_s6_p2_opt2_1", "Apapun / sebarang", "", R.drawable.art_log_question, true),
            PictureOption("u68_s6_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u68_s6_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u68_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "直接",
        targetPinyin = "zhíjiē",
        targetTranslation = "Langsung / lugas",
        correctAnswer = "Langsung / lugas",
        audioToSpeak = "直接",
        pictureOptions = listOf(
            PictureOption("u68_s6_p2_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u68_s6_p2_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u68_s6_p2_q3_pc1_opt3", "Langsung / lugas", "", R.drawable.art_rel_care, true),
            PictureOption("u68_s6_p2_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u68_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u68_s6_p2_m3_1", "直接", "zhíjiē", "Langsung / lugas"),
            MatchPairItem("u68_s6_p2_m3_2", "指", "zhǐ", "Menunjuk / merujuk"),
            MatchPairItem("u68_s6_p2_m3_3", "任何", "rènhé", "Apapun / sebarang")
        )
    ),

    Exercise(
        id = "u68_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menunjuk / merujuk",
        sentenceWithBlank = "指 (________)",
        targetHanzi = "指",
        targetPinyin = "zhǐ",
        correctAnswer = "zhi",
        keyboardKeys = listOf("z", "h", "i", "a", "e", "o", "u", "n", "g", "s", "t", "l"),
        audioToSpeak = "指"
    ),

    Exercise(
        id = "u68_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Apapun / sebarang",
        sentenceWithBlank = "任何 (________)",
        targetHanzi = "任何",
        targetPinyin = "rènhé",
        correctAnswer = "renhe",
        keyboardKeys = listOf("r", "e", "n", "h", "a", "i", "o", "u", "g", "s", "t", "l"),
        audioToSpeak = "任何"
    ),

    Exercise(
        id = "u68_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 指着 地图 给 我 看。",
        targetPinyin = "Tā zhǐzhe dìtú gěi wǒ kàn.",
        targetTranslation = "Dia menunjuk peta untuk memperlihatkannya padaku.",
        correctAnswer = "Dia menunjuk peta untuk memperlihatkannya padaku.",
        audioToSpeak = "他指着地图给我看。",
        options = listOf(
            "Dia menunjuk peta untuk memperlihatkannya padaku.",
            "Saya sedang mencari data di komputer.",
            "Tolong periksa isi kontrak dengan teliti.",
            "Buku ini dibagi menjadi tiga bagian."
        )
    ),

    Exercise(
        id = "u68_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "你 可以 直接 去 办公室 找他。",
        targetPinyin = "Nǐ kěyǐ zhíjiē qù bàngōngshì zhǎotā.",
        targetTranslation = "Kamu bisa langsung ke kantor menemuinya.",
        correctAnswer = "Kamu bisa langsung ke kantor menemuinya.",
        illustrationRes = 0,
        audioToSpeak = "你可以直接去办公室找他。",
        options = listOf(
            "Kamu bisa langsung ke kantor menemuinya.",
            "Saya tidak punya masalah apapun.",
            "Dia menunjuk peta untuk memperlihatkannya padaku.",
            "Sejak saat itu dia sangat giat."
        )
    ),

    Exercise(
        id = "u68_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia menunjuk peta untuk memperlihatkannya padaku.",
        targetHanzi = "他 指着 地图 给 我 看。",
        targetPinyin = "Tā zhǐzhe dìtú gěi wǒ kàn.",
        wordChips = listOf("他:Tā", "给:gěi", "我:wǒ", "指着:zhǐzhe", "看。:kàn.", "地图:dìtú"),
        correctAnswer = "他,指着,地图,给,我,看。",
        illustrationRes = 0,
        audioToSpeak = "他指着地图给我看。"
    ),

    Exercise(
        id = "u68_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kamu bisa langsung ke kantor menemuinya.",
        targetHanzi = "你 可以 直接 去 办公室 找他。",
        targetPinyin = "Nǐ kěyǐ zhíjiē qù bàngōngshì zhǎotā.",
        wordChips = listOf("你:Nǐ", "直接:zhíjiē", "去:qù", "可以:kěyǐ", "找他。:zhǎotā.", "办公室:bàngōngshì"),
        correctAnswer = "你,可以,直接,去,办公室,找他。",
        audioToSpeak = "你可以直接去办公室找他。"
    )
)
