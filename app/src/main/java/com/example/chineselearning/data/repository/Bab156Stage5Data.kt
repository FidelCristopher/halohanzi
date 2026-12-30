package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab156Stage5Part1Exercises = listOf(
    Exercise(
        id = "u156_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "记者采访了他。",
        targetPinyin = "Jìzhě cǎifǎng le tā.",
        targetTranslation = "Wartawan mewawancarainya.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("了:le", "记者:Jìzhě", "采访:cǎifǎng", "他。:tā."),
        correctAnswer = "记者,采访,了,他。",
        audioToSpeak = "记者采访了他。"
    ),
    Exercise(
        id = "u156_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我请求你帮忙。",
        targetPinyin = "Wǒ qǐngqiú nǐ bāngmáng.",
        targetTranslation = "Saya memohon bantuanmu.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("你:nǐ", "我:Wǒ", "帮忙。:bāngmáng.", "请求:qǐngqiú"),
        correctAnswer = "我,请求,你,帮忙。",
        audioToSpeak = "我请求你帮忙。"
    ),
    Exercise(
        id = "u156_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "记者采访了他。",
        targetPinyin = "Jìzhě cǎifǎng le tā.",
        targetTranslation = "Wartawan mewawancarainya.",
        sentenceWithBlank = "____ 采访 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("记者:Jìzhě", "他。:tā.", "了:le", "采访:cǎifǎng"),
        correctAnswer = "记者,他。",
        audioToSpeak = "记者采访了他。"
    ),
    Exercise(
        id = "u156_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我请求你帮忙。",
        targetPinyin = "Wǒ qǐngqiú nǐ bāngmáng.",
        targetTranslation = "Saya memohon bantuanmu.",
        sentenceWithBlank = "____ 请求 你 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "帮忙。:bāngmáng.", "你:nǐ", "请求:qǐngqiú"),
        correctAnswer = "我,帮忙。",
        audioToSpeak = "我请求你帮忙。"
    ),
    Exercise(
        id = "u156_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "采访",
        targetPinyin = "cǎifǎng",
        targetTranslation = "Mewawancarai",
        correctAnswer = "Mewawancarai",
        audioToSpeak = "采访",
        pictureOptions = listOf(
            PictureOption("u156_s5_p1_opt1_1", "Mewawancarai", "", R.drawable.art_weather_sunny, true),
            PictureOption("u156_s5_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u156_s5_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u156_s5_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u156_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "宣传",
        targetPinyin = "xuānchuán",
        targetTranslation = "Mempromosikan / publikasi",
        correctAnswer = "Mempromosikan / publikasi",
        audioToSpeak = "宣传",
        pictureOptions = listOf(
            PictureOption("u156_s5_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u156_s5_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u156_s5_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u156_s5_p1_opt2_1", "Mempromosikan / publikasi", "", R.drawable.art_nature_bird, true)
        )
    ),

    Exercise(
        id = "u156_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "请求",
        targetPinyin = "qǐngqiú",
        targetTranslation = "Meminta / permohonan",
        correctAnswer = "Meminta / permohonan",
        audioToSpeak = "请求",
        pictureOptions = listOf(
            PictureOption("u156_s5_p1_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u156_s5_p1_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u156_s5_p1_q3_pc1_opt2", "Meminta / permohonan", "", R.drawable.art_expr_hey_oh, true),
            PictureOption("u156_s5_p1_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u156_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u156_s5_p1_m3_1", "采访", "cǎifǎng", "Mewawancarai"),
            MatchPairItem("u156_s5_p1_m3_2", "宣传", "xuānchuán", "Mempromosikan / publikasi"),
            MatchPairItem("u156_s5_p1_m3_3", "请求", "qǐngqiú", "Meminta / permohonan")
        )
    ),

    Exercise(
        id = "u156_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mewawancarai",
        sentenceWithBlank = "采访 (________)",
        targetHanzi = "采访",
        targetPinyin = "cǎifǎng",
        correctAnswer = "caifang",
        keyboardKeys = listOf("c", "a", "i", "f", "n", "g", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "采访"
    ),

    Exercise(
        id = "u156_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mempromosikan / publikasi",
        sentenceWithBlank = "宣传 (________)",
        targetHanzi = "宣传",
        targetPinyin = "xuānchuán",
        correctAnswer = "xuanchuan",
        keyboardKeys = listOf("x", "u", "a", "n", "c", "h", "e", "i", "o", "g", "s", "t"),
        audioToSpeak = "宣传"
    ),

    Exercise(
        id = "u156_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "记者 采访 了 他。",
        targetPinyin = "Jìzhě cǎifǎng le tā.",
        targetTranslation = "Wartawan mewawancarainya.",
        correctAnswer = "Wartawan mewawancarainya.",
        audioToSpeak = "记者采访了他。",
        options = listOf(
            "Wartawan mewawancarainya.",
            "Apakah kamu punya cukup uang?",
            "Suhu udara sedang naik.",
            "Industri ini sangat bagus."
        )
    ),

    Exercise(
        id = "u156_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 请求 你 帮忙。",
        targetPinyin = "Wǒ qǐngqiú nǐ bāngmáng.",
        targetTranslation = "Saya memohon bantuanmu.",
        correctAnswer = "Saya memohon bantuanmu.",
        illustrationRes = 0,
        audioToSpeak = "我请求你帮忙。",
        options = listOf(
            "Saya memohon bantuanmu.",
            "Perusahaan sedang mempromosikan acara baru.",
            "Guru menyetujui permohonan saya.",
            "Saya ingin mencoba sebentar."
        )
    ),

    Exercise(
        id = "u156_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Wartawan mewawancarainya.",
        targetHanzi = "记者 采访 了 他。",
        targetPinyin = "Jìzhě cǎifǎng le tā.",
        wordChips = listOf("了:le", "记者:Jìzhě", "采访:cǎifǎng", "他。:tā."),
        correctAnswer = "记者,采访,了,他。",
        illustrationRes = 0,
        audioToSpeak = "记者采访了他。"
    ),

    Exercise(
        id = "u156_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya memohon bantuanmu.",
        targetHanzi = "我 请求 你 帮忙。",
        targetPinyin = "Wǒ qǐngqiú nǐ bāngmáng.",
        wordChips = listOf("你:nǐ", "我:Wǒ", "帮忙。:bāngmáng.", "请求:qǐngqiú"),
        correctAnswer = "我,请求,你,帮忙。",
        audioToSpeak = "我请求你帮忙。"
    )
)

val bab156Stage5Part2Exercises = listOf(
    Exercise(
        id = "u156_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "宣传",
        targetPinyin = "xuānchuán",
        targetTranslation = "Mempromosikan / publikasi",
        correctAnswer = "Mempromosikan / publikasi",
        audioToSpeak = "宣传",
        pictureOptions = listOf(
            PictureOption("u156_s5_p2_opt1_1", "Mempromosikan / publikasi", "", R.drawable.art_nature_bird, true),
            PictureOption("u156_s5_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u156_s5_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u156_s5_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u156_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "请求",
        targetPinyin = "qǐngqiú",
        targetTranslation = "Meminta / permohonan",
        correctAnswer = "Meminta / permohonan",
        audioToSpeak = "请求",
        pictureOptions = listOf(
            PictureOption("u156_s5_p2_opt2_1", "Meminta / permohonan", "", R.drawable.art_expr_hey_oh, true),
            PictureOption("u156_s5_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u156_s5_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u156_s5_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u156_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "采访",
        targetPinyin = "cǎifǎng",
        targetTranslation = "Mewawancarai",
        correctAnswer = "Mewawancarai",
        audioToSpeak = "采访",
        pictureOptions = listOf(
            PictureOption("u156_s5_p2_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u156_s5_p2_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u156_s5_p2_q3_pc1_opt4", "Mewawancarai", "", R.drawable.art_weather_sunny, true),
            PictureOption("u156_s5_p2_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u156_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u156_s5_p2_m3_1", "采访", "cǎifǎng", "Mewawancarai"),
            MatchPairItem("u156_s5_p2_m3_2", "宣传", "xuānchuán", "Mempromosikan / publikasi"),
            MatchPairItem("u156_s5_p2_m3_3", "请求", "qǐngqiú", "Meminta / permohonan")
        )
    ),

    Exercise(
        id = "u156_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mempromosikan / publikasi",
        sentenceWithBlank = "宣传 (________)",
        targetHanzi = "宣传",
        targetPinyin = "xuānchuán",
        correctAnswer = "xuanchuan",
        keyboardKeys = listOf("x", "u", "a", "n", "c", "h", "e", "i", "o", "g", "s", "t"),
        audioToSpeak = "宣传"
    ),

    Exercise(
        id = "u156_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Meminta / permohonan",
        sentenceWithBlank = "请求 (________)",
        targetHanzi = "请求",
        targetPinyin = "qǐngqiú",
        correctAnswer = "qingqiu",
        keyboardKeys = listOf("q", "i", "n", "g", "u", "a", "e", "o", "h", "s", "t", "l"),
        audioToSpeak = "请求"
    ),

    Exercise(
        id = "u156_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "公司 正在 宣传 新 活动。",
        targetPinyin = "Gōngsī zhèngzài xuānchuán xīn huódòng.",
        targetTranslation = "Perusahaan sedang mempromosikan acara baru.",
        correctAnswer = "Perusahaan sedang mempromosikan acara baru.",
        audioToSpeak = "公司正在宣传新活动。",
        options = listOf(
            "Perusahaan sedang mempromosikan acara baru.",
            "Suhu udara sedang naik.",
            "Industri ini sangat bagus.",
            "Saya ingin meningkatkan kemampuan diri sendiri."
        )
    ),

    Exercise(
        id = "u156_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "老师 同意 了 我 的 请求。",
        targetPinyin = "Lǎoshī tóngyì le wǒ de qǐngqiú.",
        targetTranslation = "Guru menyetujui permohonan saya.",
        correctAnswer = "Guru menyetujui permohonan saya.",
        illustrationRes = 0,
        audioToSpeak = "老师同意了我的请求。",
        options = listOf(
            "Guru menyetujui permohonan saya.",
            "Perusahaan sedang mempromosikan acara baru.",
            "Saya ingin mencoba sebentar.",
            "Aplikasi ini sangat mudah digunakan."
        )
    ),

    Exercise(
        id = "u156_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Perusahaan sedang mempromosikan acara baru.",
        targetHanzi = "公司 正在 宣传 新 活动。",
        targetPinyin = "Gōngsī zhèngzài xuānchuán xīn huódòng.",
        wordChips = listOf("新:xīn", "活动。:huódòng.", "公司:Gōngsī", "宣传:xuānchuán", "正在:zhèngzài"),
        correctAnswer = "公司,正在,宣传,新,活动。",
        illustrationRes = 0,
        audioToSpeak = "公司正在宣传新活动。"
    ),

    Exercise(
        id = "u156_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Guru menyetujui permohonan saya.",
        targetHanzi = "老师 同意 了 我 的 请求。",
        targetPinyin = "Lǎoshī tóngyì le wǒ de qǐngqiú.",
        wordChips = listOf("同意:tóngyì", "的:de", "了:le", "请求。:qǐngqiú.", "老师:Lǎoshī", "我:wǒ"),
        correctAnswer = "老师,同意,了,我,的,请求。",
        audioToSpeak = "老师同意了我的请求。"
    )
)
