package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab205Stage1Part1Exercises = listOf(
    Exercise(
        id = "u205_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这份荣誉属于团队里的每一位成员",
        targetPinyin = "Zhè fèn róngyù shǔyú tuánduì lǐ de měi yí wèi chéngyuán",
        targetTranslation = "Kehormatan ini milik setiap anggota di dalam tim.",
        dialogueSpeakerText = "这家老字号面馆在当地很有名气",
        dialogueSpeakerPinyin = "Zhè jiā lǎozìhào miànguǎn zài dāngdì hěn yǒu míngqi",
        dialogueBlankIsFirst = true,
        wordChips = listOf("团队:tuánduì", "位:wèi", "这:Zhè", "份:fèn", "一:yí", "荣誉:róngyù", "成员:chéngyuán", "属于:shǔyú", "每:měi", "里:lǐ", "的:de"),
        correctAnswer = "这,份,荣誉,属于,团队,里,的,每,一,位,成员",
        audioToSpeak = "这份荣誉属于团队里的每一位成员"
    ),
    Exercise(
        id = "u205_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这家老字号面馆在当地很有名气",
        targetPinyin = "Zhè jiā lǎozìhào miànguǎn zài dāngdì hěn yǒu míngqi",
        targetTranslation = "Kedai mie legendaris ini sangat terkenal di daerah ini.",
        dialogueSpeakerText = "这份荣誉属于团队里的每一位成员",
        dialogueSpeakerPinyin = "Zhè fèn róngyù shǔyú tuánduì lǐ de měi yí wèi chéngyuán",
        dialogueBlankIsFirst = false,
        wordChips = listOf("当地:dāngdì", "老字号:lǎozìhào", "名气:míngqi", "家:jiā", "面馆:miànguǎn", "有:yǒu", "很:hěn", "这:Zhè", "在:zài"),
        correctAnswer = "这,家,老字号,面馆,在,当地,很,有,名气",
        audioToSpeak = "这家老字号面馆在当地很有名气"
    ),
    Exercise(
        id = "u205_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这份荣誉属于团队里的每一位成员",
        targetPinyin = "Zhè fèn róngyù shǔyú tuánduì lǐ de měi yí wèi chéngyuán",
        targetTranslation = "Kehormatan ini milik setiap anggota di dalam tim.",
        sentenceWithBlank = "____ 份 荣誉 属于 团队 里 的 每 一 位 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "成员:chéngyuán", "团队:tuánduì", "位:wèi"),
        correctAnswer = "这,成员",
        audioToSpeak = "这份荣誉属于团队里的每一位成员"
    ),
    Exercise(
        id = "u205_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这家老字号面馆在当地很有名气",
        targetPinyin = "Zhè jiā lǎozìhào miànguǎn zài dāngdì hěn yǒu míngqi",
        targetTranslation = "Kedai mie legendaris ini sangat terkenal di daerah ini.",
        sentenceWithBlank = "____ 家 老字号 面馆 在 当地 很 有 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "名气:míngqi", "当地:dāngdì", "老字号:lǎozìhào"),
        correctAnswer = "这,名气",
        audioToSpeak = "这家老字号面馆在当地很有名气"
    ),
    Exercise(
        id = "u205_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "荣誉",
        targetPinyin = "róngyù",
        targetTranslation = "kehormatan / penghargaan",
        correctAnswer = "kehormatan / penghargaan",
        audioToSpeak = "荣誉",
        pictureOptions = listOf(
            PictureOption("u205_s1_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u205_s1_p1_opt1_1", "kehormatan / penghargaan", "", R.drawable.art_eval_trophy, true),
            PictureOption("u205_s1_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u205_s1_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u205_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "名气",
        targetPinyin = "míngqi",
        targetTranslation = "reputasi / ketenaran",
        correctAnswer = "reputasi / ketenaran",
        audioToSpeak = "名气",
        pictureOptions = listOf(
            PictureOption("u205_s1_p1_opt2_1", "reputasi / ketenaran", "", R.drawable.art_eval_trophy, true),
            PictureOption("u205_s1_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u205_s1_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u205_s1_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u205_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "闻名",
        targetPinyin = "wénmíng",
        targetTranslation = "terkenal / tersohor",
        correctAnswer = "terkenal / tersohor",
        audioToSpeak = "闻名",
        pictureOptions = listOf(
            PictureOption("u205_s1_p1_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u205_s1_p1_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u205_s1_p1_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u205_s1_p1_q3_pc1_opt4", "terkenal / tersohor", "", R.drawable.art_eval_trophy, true)
        )
    ),
    Exercise(
        id = "u205_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u205_s1_p1_m3_1", "荣誉", "róngyù", "kehormatan / penghargaan"),
            MatchPairItem("u205_s1_p1_m3_2", "名气", "míngqi", "reputasi / ketenaran"),
            MatchPairItem("u205_s1_p1_m3_3", "闻名", "wénmíng", "terkenal / tersohor")
        )
    ),

    Exercise(
        id = "u205_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kehormatan / penghargaan",
        sentenceWithBlank = "荣誉 (________)",
        targetHanzi = "荣誉",
        targetPinyin = "róngyù",
        correctAnswer = "rongyu",
        keyboardKeys = listOf("r", "o", "n", "g", "y", "u", "a", "e", "i", "h", "s", "t"),
        audioToSpeak = "荣誉"
    ),

    Exercise(
        id = "u205_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "reputasi / ketenaran",
        sentenceWithBlank = "名气 (________)",
        targetHanzi = "名气",
        targetPinyin = "míngqi",
        correctAnswer = "mingqi",
        keyboardKeys = listOf("m", "i", "n", "g", "q", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "名气"
    ),

    Exercise(
        id = "u205_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 份 荣誉 属于 团队 里 的 每 一 位 成员",
        targetPinyin = "Zhè fèn róngyù shǔyú tuánduì lǐ de měi yí wèi chéngyuán",
        targetTranslation = "Kehormatan ini milik setiap anggota di dalam tim.",
        correctAnswer = "Kehormatan ini milik setiap anggota di dalam tim.",
        audioToSpeak = "这份荣誉属于团队里的每一位成员",
        options = listOf(
            "Kehormatan ini milik setiap anggota di dalam tim.",
            "Para juri menyampaikan apresiasi tinggi pada kreativitasnya.",
            "Semua serempak menyetujui usulan yang layak ini.",
            "Saya pasti berusaha agar tidak mengecewakan harapan orang tua."
        )
    ),

    Exercise(
        id = "u205_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 家 老字号 面馆 在 当地 很 有 名气",
        targetPinyin = "Zhè jiā lǎozìhào miànguǎn zài dāngdì hěn yǒu míngqi",
        targetTranslation = "Kedai mie legendaris ini sangat terkenal di daerah ini.",
        correctAnswer = "Kedai mie legendaris ini sangat terkenal di daerah ini.",
        illustrationRes = 0,
        audioToSpeak = "这家老字号面馆在当地很有名气",
        options = listOf(
            "Kedai mie legendaris ini sangat terkenal di daerah ini.",
            "Saya pasti berusaha agar tidak mengecewakan harapan orang tua.",
            "Guru sangat mengapresiasi kemampuannya berpikir mandiri.",
            "Di lomba kali ini peringkat tim kita naik tiga posisi."
        )
    ),

    Exercise(
        id = "u205_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kehormatan ini milik setiap anggota di dalam tim.",
        targetHanzi = "这 份 荣誉 属于 团队 里 的 每 一 位 成员",
        targetPinyin = "Zhè fèn róngyù shǔyú tuánduì lǐ de měi yí wèi chéngyuán",
        wordChips = listOf("团队:tuánduì", "位:wèi", "这:Zhè", "份:fèn", "一:yí", "荣誉:róngyù", "成员:chéngyuán", "属于:shǔyú", "每:měi", "里:lǐ", "的:de"),
        correctAnswer = "这,份,荣誉,属于,团队,里,的,每,一,位,成员",
        illustrationRes = 0,
        audioToSpeak = "这份荣誉属于团队里的每一位成员"
    ),

    Exercise(
        id = "u205_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kedai mie legendaris ini sangat terkenal di daerah ini.",
        targetHanzi = "这 家 老字号 面馆 在 当地 很 有 名气",
        targetPinyin = "Zhè jiā lǎozìhào miànguǎn zài dāngdì hěn yǒu míngqi",
        wordChips = listOf("当地:dāngdì", "老字号:lǎozìhào", "名气:míngqi", "家:jiā", "面馆:miànguǎn", "有:yǒu", "很:hěn", "这:Zhè", "在:zài"),
        correctAnswer = "这,家,老字号,面馆,在,当地,很,有,名气",
        audioToSpeak = "这家老字号面馆在当地很有名气"
    )
)

val bab205Stage1Part2Exercises = listOf(
    Exercise(
        id = "u205_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "名气",
        targetPinyin = "míngqi",
        targetTranslation = "reputasi / ketenaran",
        correctAnswer = "reputasi / ketenaran",
        audioToSpeak = "名气",
        pictureOptions = listOf(
            PictureOption("u205_s1_p2_opt1_1", "reputasi / ketenaran", "", R.drawable.art_eval_trophy, true),
            PictureOption("u205_s1_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u205_s1_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u205_s1_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u205_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "闻名",
        targetPinyin = "wénmíng",
        targetTranslation = "terkenal / tersohor",
        correctAnswer = "terkenal / tersohor",
        audioToSpeak = "闻名",
        pictureOptions = listOf(
            PictureOption("u205_s1_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u205_s1_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u205_s1_p2_opt2_1", "terkenal / tersohor", "", R.drawable.art_eval_trophy, true),
            PictureOption("u205_s1_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u205_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "荣誉",
        targetPinyin = "róngyù",
        targetTranslation = "kehormatan / penghargaan",
        correctAnswer = "kehormatan / penghargaan",
        audioToSpeak = "荣誉",
        pictureOptions = listOf(
            PictureOption("u205_s1_p2_q3_pc1_opt2", "kehormatan / penghargaan", "", R.drawable.art_eval_trophy, true),
            PictureOption("u205_s1_p2_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u205_s1_p2_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u205_s1_p2_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u205_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u205_s1_p2_m3_1", "荣誉", "róngyù", "kehormatan / penghargaan"),
            MatchPairItem("u205_s1_p2_m3_2", "名气", "míngqi", "reputasi / ketenaran"),
            MatchPairItem("u205_s1_p2_m3_3", "闻名", "wénmíng", "terkenal / tersohor")
        )
    ),

    Exercise(
        id = "u205_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "reputasi / ketenaran",
        sentenceWithBlank = "名气 (________)",
        targetHanzi = "名气",
        targetPinyin = "míngqi",
        correctAnswer = "mingqi",
        keyboardKeys = listOf("m", "i", "n", "g", "q", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "名气"
    ),

    Exercise(
        id = "u205_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terkenal / tersohor",
        sentenceWithBlank = "闻名 (________)",
        targetHanzi = "闻名",
        targetPinyin = "wénmíng",
        correctAnswer = "wenming",
        keyboardKeys = listOf("w", "e", "n", "m", "i", "g", "a", "o", "u", "h", "s", "t"),
        audioToSpeak = "闻名"
    ),

    Exercise(
        id = "u205_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "桂林 以 美丽 的 山水 风景 闻名 天下",
        targetPinyin = "Guìlín yǐ měilì de shānshuǐ fēngjǐng wénmíng tiānxià",
        targetTranslation = "Guilin tersohor di seluruh dunia karena pemandangan gunung dan sungainya.",
        correctAnswer = "Guilin tersohor di seluruh dunia karena pemandangan gunung dan sungainya.",
        audioToSpeak = "桂林以美丽的山水风景闻名天下",
        options = listOf(
            "Guilin tersohor di seluruh dunia karena pemandangan gunung dan sungainya.",
            "Semua serempak menyetujui usulan yang layak ini.",
            "Saya pasti berusaha agar tidak mengecewakan harapan orang tua.",
            "Guru sangat mengapresiasi kemampuannya berpikir mandiri."
        )
    ),

    Exercise(
        id = "u205_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 非常 珍惜 自己 多年 积累 的 荣誉",
        targetPinyin = "Tā fēicháng zhēnxī zìjǐ duōnián jīlěi de róngyù",
        targetTranslation = "Dia sangat menghargai kehormatan yang diraih bertahun-tahun.",
        correctAnswer = "Dia sangat menghargai kehormatan yang diraih bertahun-tahun.",
        illustrationRes = 0,
        audioToSpeak = "他非常珍惜自己多年积累的荣誉",
        options = listOf(
            "Dia sangat menghargai kehormatan yang diraih bertahun-tahun.",
            "Guru sangat mengapresiasi kemampuannya berpikir mandiri.",
            "Di lomba kali ini peringkat tim kita naik tiga posisi.",
            "Jalan ini dinamai menurut nama seorang ilmuwan."
        )
    ),

    Exercise(
        id = "u205_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Guilin tersohor di seluruh dunia karena pemandangan gunung dan sungainya.",
        targetHanzi = "桂林 以 美丽 的 山水 风景 闻名 天下",
        targetPinyin = "Guìlín yǐ měilì de shānshuǐ fēngjǐng wénmíng tiānxià",
        wordChips = listOf("山水:shānshuǐ", "天下:tiānxià", "风景:fēngjǐng", "以:yǐ", "桂林:Guìlín", "的:de", "闻名:wénmíng", "美丽:měilì"),
        correctAnswer = "桂林,以,美丽,的,山水,风景,闻名,天下",
        illustrationRes = 0,
        audioToSpeak = "桂林以美丽的山水风景闻名天下"
    ),

    Exercise(
        id = "u205_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia sangat menghargai kehormatan yang diraih bertahun-tahun.",
        targetHanzi = "他 非常 珍惜 自己 多年 积累 的 荣誉",
        targetPinyin = "Tā fēicháng zhēnxī zìjǐ duōnián jīlěi de róngyù",
        wordChips = listOf("积累:jīlěi", "荣誉:róngyù", "他:Tā", "的:de", "珍惜:zhēnxī", "多年:duōnián", "自己:zìjǐ", "非常:fēicháng"),
        correctAnswer = "他,非常,珍惜,自己,多年,积累,的,荣誉",
        audioToSpeak = "他非常珍惜自己多年积累的荣誉"
    )
)
