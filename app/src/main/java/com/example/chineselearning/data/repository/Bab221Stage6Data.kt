package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab221Stage6Part1Exercises = listOf(
    Exercise(
        id = "u221_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "经过再三考虑他决定接受这份新工作",
        targetPinyin = "Jīngguò zàisān kǎolǜ tā juédìng jiēshòu zhè fèn xīn gōngzuò",
        targetTranslation = "Setelah mempertimbangkan berkali-kali dia memutuskan menerima kerja baru ini.",
        dialogueSpeakerText = "堵车耽误了我们半个小时的时间",
        dialogueSpeakerPinyin = "Dǔchē dānwu le wǒmen bàn gè xiǎoshí de shíjiān",
        dialogueBlankIsFirst = true,
        wordChips = listOf("工作:gōngzuò", "新:xīn", "经过:Jīngguò", "决定:juédìng", "这:zhè", "再三:zàisān", "考虑:kǎolǜ", "他:tā", "接受:jiēshòu", "份:fèn"),
        correctAnswer = "经过,再三,考虑,他,决定,接受,这,份,新,工作",
        audioToSpeak = "经过再三考虑他决定接受这份新工作"
    ),
    Exercise(
        id = "u221_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "堵车耽误了我们半个小时的时间",
        targetPinyin = "Dǔchē dānwu le wǒmen bàn gè xiǎoshí de shíjiān",
        targetTranslation = "Kemacetan menghambat waktu kami selama setengah jam.",
        dialogueSpeakerText = "经过再三考虑他决定接受这份新工作",
        dialogueSpeakerPinyin = "Jīngguò zàisān kǎolǜ tā juédìng jiēshòu zhè fèn xīn gōngzuò",
        dialogueBlankIsFirst = false,
        wordChips = listOf("耽误:dānwu", "了:le", "的:de", "半:bàn", "时间:shíjiān", "个:gè", "我们:wǒmen", "堵车:Dǔchē", "小时:xiǎoshí"),
        correctAnswer = "堵车,耽误,了,我们,半,个,小时,的,时间",
        audioToSpeak = "堵车耽误了我们半个小时的时间"
    ),
    Exercise(
        id = "u221_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "经过再三考虑他决定接受这份新工作",
        targetPinyin = "Jīngguò zàisān kǎolǜ tā juédìng jiēshòu zhè fèn xīn gōngzuò",
        targetTranslation = "Setelah mempertimbangkan berkali-kali dia memutuskan menerima kerja baru ini.",
        sentenceWithBlank = "____ 再三 考虑 他 决定 接受 这 份 新 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("经过:Jīngguò", "工作:gōngzuò", "新:xīn", "决定:juédìng"),
        correctAnswer = "经过,工作",
        audioToSpeak = "经过再三考虑他决定接受这份新工作"
    ),
    Exercise(
        id = "u221_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "堵车耽误了我们半个小时的时间",
        targetPinyin = "Dǔchē dānwu le wǒmen bàn gè xiǎoshí de shíjiān",
        targetTranslation = "Kemacetan menghambat waktu kami selama setengah jam.",
        sentenceWithBlank = "____ 耽误 了 我们 半 个 小时 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("堵车:Dǔchē", "时间:shíjiān", "耽误:dānwu", "了:le"),
        correctAnswer = "堵车,时间",
        audioToSpeak = "堵车耽误了我们半个小时的时间"
    ),
    Exercise(
        id = "u221_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "再三",
        targetPinyin = "zàisān",
        targetTranslation = "berkali-kali",
        correctAnswer = "berkali-kali",
        audioToSpeak = "再三",
        pictureOptions = listOf(
            PictureOption("u221_s6_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u221_s6_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u221_s6_p1_opt1_1", "berkali-kali", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u221_s6_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u221_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "耽误",
        targetPinyin = "dānwu",
        targetTranslation = "menghambat / menunda",
        correctAnswer = "menghambat / menunda",
        audioToSpeak = "耽误",
        pictureOptions = listOf(
            PictureOption("u221_s6_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u221_s6_p1_opt2_1", "menghambat / menunda", "", R.drawable.art_calendar_clock, true),
            PictureOption("u221_s6_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u221_s6_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u221_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "可怜",
        targetPinyin = "kělián",
        targetTranslation = "kasihan / menyedihkan",
        correctAnswer = "kasihan / menyedihkan",
        audioToSpeak = "可怜",
        pictureOptions = listOf(
            PictureOption("u221_s6_p1_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u221_s6_p1_q3_pc1_opt4", "kasihan / menyedihkan", "", R.drawable.art_rel_care, true),
            PictureOption("u221_s6_p1_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u221_s6_p1_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u221_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u221_s6_p1_m3_1", "再三", "zàisān", "berkali-kali"),
            MatchPairItem("u221_s6_p1_m3_2", "耽误", "dānwu", "menghambat / menunda"),
            MatchPairItem("u221_s6_p1_m3_3", "可怜", "kělián", "kasihan / menyedihkan")
        )
    ),

    Exercise(
        id = "u221_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berkali-kali",
        sentenceWithBlank = "再三 (________)",
        targetHanzi = "再三",
        targetPinyin = "zàisān",
        correctAnswer = "zaisan",
        keyboardKeys = listOf("z", "a", "i", "s", "n", "e", "o", "u", "g", "h", "t", "l"),
        audioToSpeak = "再三"
    ),

    Exercise(
        id = "u221_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menghambat / menunda",
        sentenceWithBlank = "耽误 (________)",
        targetHanzi = "耽误",
        targetPinyin = "dānwu",
        correctAnswer = "danwu",
        keyboardKeys = listOf("d", "a", "n", "w", "u", "e", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "耽误"
    ),

    Exercise(
        id = "u221_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "经过 再三 考虑 他 决定 接受 这 份 新 工作",
        targetPinyin = "Jīngguò zàisān kǎolǜ tā juédìng jiēshòu zhè fèn xīn gōngzuò",
        targetTranslation = "Setelah mempertimbangkan berkali-kali dia memutuskan menerima kerja baru ini.",
        correctAnswer = "Setelah mempertimbangkan berkali-kali dia memutuskan menerima kerja baru ini.",
        audioToSpeak = "经过再三考虑他决定接受这份新工作",
        options = listOf(
            "Setelah mempertimbangkan berkali-kali dia memutuskan menerima kerja baru ini.",
            "Akhir pekan anak-anak gembira menerbangkan layangan di lapangan rumput.",
            "Mesin pencuci piring benar-benar membebaskan kedua tangan ibu.",
            "Jangan membesar-besarkan kekurangan kecil orang lain."
        )
    ),

    Exercise(
        id = "u221_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "堵车 耽误 了 我们 半 个 小时 的 时间",
        targetPinyin = "Dǔchē dānwu le wǒmen bàn gè xiǎoshí de shíjiān",
        targetTranslation = "Kemacetan menghambat waktu kami selama setengah jam.",
        correctAnswer = "Kemacetan menghambat waktu kami selama setengah jam.",
        illustrationRes = 0,
        audioToSpeak = "堵车耽误了我们半个小时的时间",
        options = listOf(
            "Kemacetan menghambat waktu kami selama setengah jam.",
            "Setelah mempertimbangkan berkali-kali dia memutuskan menerima kerja baru ini.",
            "Anak anjing yang basah kehujanan itu tampak sungguh kasihan.",
            "Jika ada urusan beri tahu lebih awal jangan sampai menghambat urusan utama."
        )
    ),

    Exercise(
        id = "u221_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah mempertimbangkan berkali-kali dia memutuskan menerima kerja baru ini.",
        targetHanzi = "经过 再三 考虑 他 决定 接受 这 份 新 工作",
        targetPinyin = "Jīngguò zàisān kǎolǜ tā juédìng jiēshòu zhè fèn xīn gōngzuò",
        wordChips = listOf("工作:gōngzuò", "新:xīn", "经过:Jīngguò", "决定:juédìng", "这:zhè", "再三:zàisān", "考虑:kǎolǜ", "他:tā", "接受:jiēshòu", "份:fèn"),
        correctAnswer = "经过,再三,考虑,他,决定,接受,这,份,新,工作",
        illustrationRes = 0,
        audioToSpeak = "经过再三考虑他决定接受这份新工作"
    ),

    Exercise(
        id = "u221_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kemacetan menghambat waktu kami selama setengah jam.",
        targetHanzi = "堵车 耽误 了 我们 半 个 小时 的 时间",
        targetPinyin = "Dǔchē dānwu le wǒmen bàn gè xiǎoshí de shíjiān",
        wordChips = listOf("耽误:dānwu", "了:le", "的:de", "半:bàn", "时间:shíjiān", "个:gè", "我们:wǒmen", "堵车:Dǔchē", "小时:xiǎoshí"),
        correctAnswer = "堵车,耽误,了,我们,半,个,小时,的,时间",
        audioToSpeak = "堵车耽误了我们半个小时的时间"
    )
)

val bab221Stage6Part2Exercises = listOf(
    Exercise(
        id = "u221_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "耽误",
        targetPinyin = "dānwu",
        targetTranslation = "menghambat / menunda",
        correctAnswer = "menghambat / menunda",
        audioToSpeak = "耽误",
        pictureOptions = listOf(
            PictureOption("u221_s6_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u221_s6_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u221_s6_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u221_s6_p2_opt1_1", "menghambat / menunda", "", R.drawable.art_calendar_clock, true)
        )
    ),

    Exercise(
        id = "u221_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "可怜",
        targetPinyin = "kělián",
        targetTranslation = "kasihan / menyedihkan",
        correctAnswer = "kasihan / menyedihkan",
        audioToSpeak = "可怜",
        pictureOptions = listOf(
            PictureOption("u221_s6_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u221_s6_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u221_s6_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u221_s6_p2_opt2_1", "kasihan / menyedihkan", "", R.drawable.art_rel_care, true)
        )
    ),

    Exercise(
        id = "u221_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "再三",
        targetPinyin = "zàisān",
        targetTranslation = "berkali-kali",
        correctAnswer = "berkali-kali",
        audioToSpeak = "再三",
        pictureOptions = listOf(
            PictureOption("u221_s6_p2_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u221_s6_p2_q3_pc1_opt4", "berkali-kali", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u221_s6_p2_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u221_s6_p2_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u221_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u221_s6_p2_m3_1", "再三", "zàisān", "berkali-kali"),
            MatchPairItem("u221_s6_p2_m3_2", "耽误", "dānwu", "menghambat / menunda"),
            MatchPairItem("u221_s6_p2_m3_3", "可怜", "kělián", "kasihan / menyedihkan")
        )
    ),

    Exercise(
        id = "u221_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menghambat / menunda",
        sentenceWithBlank = "耽误 (________)",
        targetHanzi = "耽误",
        targetPinyin = "dānwu",
        correctAnswer = "danwu",
        keyboardKeys = listOf("d", "a", "n", "w", "u", "e", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "耽误"
    ),

    Exercise(
        id = "u221_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kasihan / menyedihkan",
        sentenceWithBlank = "可怜 (________)",
        targetHanzi = "可怜",
        targetPinyin = "kělián",
        correctAnswer = "kelian",
        keyboardKeys = listOf("k", "e", "l", "i", "a", "n", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "可怜"
    ),

    Exercise(
        id = "u221_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "雨中 那 只 淋湿 的 小狗 看 起来 真 可怜",
        targetPinyin = "Yǔzhōng nà zhī línshī de xiǎogǒu kàn qǐlái zhēn kělián",
        targetTranslation = "Anak anjing yang basah kehujanan itu tampak sungguh kasihan.",
        correctAnswer = "Anak anjing yang basah kehujanan itu tampak sungguh kasihan.",
        audioToSpeak = "雨中那只淋湿的小狗看起来真可怜",
        options = listOf(
            "Anak anjing yang basah kehujanan itu tampak sungguh kasihan.",
            "Mesin pencuci piring benar-benar membebaskan kedua tangan ibu.",
            "Jangan membesar-besarkan kekurangan kecil orang lain.",
            "Rancangan desainnya mendapat pengakuan tinggi dari klien."
        )
    ),

    Exercise(
        id = "u221_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "有 事 请 提前 说 千万 别 耽误 正事",
        targetPinyin = "Yǒu shì qǐng tíqián shuō qiānwàn bié dānwu zhèngshì",
        targetTranslation = "Jika ada urusan beri tahu lebih awal jangan sampai menghambat urusan utama.",
        correctAnswer = "Jika ada urusan beri tahu lebih awal jangan sampai menghambat urusan utama.",
        illustrationRes = 0,
        audioToSpeak = "有事请提前说千万别耽误正事",
        options = listOf(
            "Jika ada urusan beri tahu lebih awal jangan sampai menghambat urusan utama.",
            "Kemacetan menghambat waktu kami selama setengah jam.",
            "Anak anjing yang basah kehujanan itu tampak sungguh kasihan.",
            "Akhir pekan kami berencana bersepeda mengelilingi danau satu putaran."
        )
    ),

    Exercise(
        id = "u221_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Anak anjing yang basah kehujanan itu tampak sungguh kasihan.",
        targetHanzi = "雨中 那 只 淋湿 的 小狗 看 起来 真 可怜",
        targetPinyin = "Yǔzhōng nà zhī línshī de xiǎogǒu kàn qǐlái zhēn kělián",
        wordChips = listOf("淋湿:línshī", "起来:qǐlái", "的:de", "只:zhī", "可怜:kělián", "那:nà", "真:zhēn", "雨中:Yǔzhōng", "小狗:xiǎogǒu", "看:kàn"),
        correctAnswer = "雨中,那,只,淋湿,的,小狗,看,起来,真,可怜",
        illustrationRes = 0,
        audioToSpeak = "雨中那只淋湿的小狗看起来真可怜"
    ),

    Exercise(
        id = "u221_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jika ada urusan beri tahu lebih awal jangan sampai menghambat urusan utama.",
        targetHanzi = "有 事 请 提前 说 千万 别 耽误 正事",
        targetPinyin = "Yǒu shì qǐng tíqián shuō qiānwàn bié dānwu zhèngshì",
        wordChips = listOf("说:shuō", "提前:tíqián", "有:Yǒu", "别:bié", "千万:qiānwàn", "正事:zhèngshì", "耽误:dānwu", "请:qǐng", "事:shì"),
        correctAnswer = "有,事,请,提前,说,千万,别,耽误,正事",
        audioToSpeak = "有事请提前说千万别耽误正事"
    )
)
