package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab134Stage4Part1Exercises = listOf(
    Exercise(
        id = "u134_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请代我问好。",
        targetPinyin = "Qǐng dài wǒ wènhǎo.",
        targetTranslation = "Tolong sampaikan salam saya.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("问好。:wènhǎo.", "我:wǒ", "代:dài", "请:Qǐng"),
        correctAnswer = "请,代,我,问好。",
        audioToSpeak = "请代我问好。"
    ),
    Exercise(
        id = "u134_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这是八十年代的歌。",
        targetPinyin = "Zhèshì bāshí niándài de gē.",
        targetTranslation = "Ini lagu era tahun delapan puluhan.",
        dialogueSpeakerText = "请问，是什么时候？",
        dialogueSpeakerPinyin = "Qǐngwèn, shì shénme shíhou?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("年代:niándài", "八十:bāshí", "歌。:gē.", "的:de", "这是:Zhèshì"),
        correctAnswer = "这是,八十,年代,的,歌。",
        audioToSpeak = "这是八十年代的歌。"
    ),
    Exercise(
        id = "u134_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请代我问好。",
        targetPinyin = "Qǐng dài wǒ wènhǎo.",
        targetTranslation = "Tolong sampaikan salam saya.",
        sentenceWithBlank = "____ 代 我 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "问好。:wènhǎo.", "我:wǒ", "代:dài"),
        correctAnswer = "请,问好。",
        audioToSpeak = "请代我问好。"
    ),
    Exercise(
        id = "u134_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这是八十年代的歌。",
        targetPinyin = "Zhèshì bāshí niándài de gē.",
        targetTranslation = "Ini lagu era tahun delapan puluhan.",
        sentenceWithBlank = "____ 八十 年代 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这是:Zhèshì", "歌。:gē.", "年代:niándài", "八十:bāshí"),
        correctAnswer = "这是,歌。",
        audioToSpeak = "这是八十年代的歌。"
    ),
    Exercise(
        id = "u134_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "代",
        targetPinyin = "dài",
        targetTranslation = "generasi; mewakili",
        correctAnswer = "generasi; mewakili",
        audioToSpeak = "代",
        pictureOptions = listOf(
            PictureOption("u134_s4_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u134_s4_p1_opt1_1", "generasi; mewakili", "", R.drawable.art_med_healthy, true),
            PictureOption("u134_s4_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u134_s4_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u134_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一代",
        targetPinyin = "yídài",
        targetTranslation = "satu generasi",
        correctAnswer = "satu generasi",
        audioToSpeak = "一代",
        pictureOptions = listOf(
            PictureOption("u134_s4_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u134_s4_p1_opt2_1", "satu generasi", "", R.drawable.art_med_healthy, true),
            PictureOption("u134_s4_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u134_s4_p1_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u134_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "年代",
        targetPinyin = "niándài",
        targetTranslation = "era, dekade",
        correctAnswer = "era, dekade",
        audioToSpeak = "年代",
        pictureOptions = listOf(
            PictureOption("u134_s4_p1_q3_pc1_opt4", "era, dekade", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u134_s4_p1_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u134_s4_p1_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u134_s4_p1_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u134_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u134_s4_p1_m3_1", "代", "dài", "generasi; mewakili"),
            MatchPairItem("u134_s4_p1_m3_2", "一代", "yídài", "satu generasi"),
            MatchPairItem("u134_s4_p1_m3_3", "年代", "niándài", "era, dekade")
        )
    ),

    Exercise(
        id = "u134_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "generasi; mewakili",
        sentenceWithBlank = "代 (________)",
        targetHanzi = "代",
        targetPinyin = "dài",
        correctAnswer = "dai",
        keyboardKeys = listOf("d", "a", "i", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "代"
    ),

    Exercise(
        id = "u134_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "satu generasi",
        sentenceWithBlank = "一代 (________)",
        targetHanzi = "一代",
        targetPinyin = "yídài",
        correctAnswer = "yidai",
        keyboardKeys = listOf("y", "i", "d", "a", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "一代"
    ),

    Exercise(
        id = "u134_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 代 我 问好。",
        targetPinyin = "Qǐng dài wǒ wènhǎo.",
        targetTranslation = "Tolong sampaikan salam saya.",
        correctAnswer = "Tolong sampaikan salam saya.",
        audioToSpeak = "请代我问好。",
        options = listOf(
            "Tolong sampaikan salam saya.",
            "Tanaman membutuhkan sinar matahari untuk tumbuh.",
            "Liburan diperpanjang dua hari karena faktor cuaca.",
            "Setiap tahap kehidupan memiliki keindahan yang berbeda."
        )
    ),

    Exercise(
        id = "u134_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这是 八十 年代 的 歌。",
        targetPinyin = "Zhèshì bāshí niándài de gē.",
        targetTranslation = "Ini lagu era tahun delapan puluhan.",
        correctAnswer = "Ini lagu era tahun delapan puluhan.",
        illustrationRes = 0,
        audioToSpeak = "这是八十年代的歌。",
        options = listOf(
            "Ini lagu era tahun delapan puluhan.",
            "Kakek sering bercerita tentang masa lalu di era itu.",
            "Kehidupan masyarakat biasa makin lama makin baik.",
            "Usaha keras bisa mengubah takdir."
        )
    ),

    Exercise(
        id = "u134_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong sampaikan salam saya.",
        targetHanzi = "请 代 我 问好。",
        targetPinyin = "Qǐng dài wǒ wènhǎo.",
        wordChips = listOf("问好。:wènhǎo.", "我:wǒ", "代:dài", "请:Qǐng"),
        correctAnswer = "请,代,我,问好。",
        illustrationRes = 0,
        audioToSpeak = "请代我问好。"
    ),

    Exercise(
        id = "u134_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ini lagu era tahun delapan puluhan.",
        targetHanzi = "这是 八十 年代 的 歌。",
        targetPinyin = "Zhèshì bāshí niándài de gē.",
        wordChips = listOf("年代:niándài", "八十:bāshí", "歌。:gē.", "的:de", "这是:Zhèshì"),
        correctAnswer = "这是,八十,年代,的,歌。",
        audioToSpeak = "这是八十年代的歌。"
    )
)

val bab134Stage4Part2Exercises = listOf(
    Exercise(
        id = "u134_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一代",
        targetPinyin = "yídài",
        targetTranslation = "satu generasi",
        correctAnswer = "satu generasi",
        audioToSpeak = "一代",
        pictureOptions = listOf(
            PictureOption("u134_s4_p2_opt1_1", "satu generasi", "", R.drawable.art_med_healthy, true),
            PictureOption("u134_s4_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u134_s4_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u134_s4_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u134_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "年代",
        targetPinyin = "niándài",
        targetTranslation = "era, dekade",
        correctAnswer = "era, dekade",
        audioToSpeak = "年代",
        pictureOptions = listOf(
            PictureOption("u134_s4_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u134_s4_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u134_s4_p2_opt2_1", "era, dekade", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u134_s4_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u134_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "代",
        targetPinyin = "dài",
        targetTranslation = "generasi; mewakili",
        correctAnswer = "generasi; mewakili",
        audioToSpeak = "代",
        pictureOptions = listOf(
            PictureOption("u134_s4_p2_q3_pc1_opt4", "generasi; mewakili", "", R.drawable.art_med_healthy, true),
            PictureOption("u134_s4_p2_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u134_s4_p2_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u134_s4_p2_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u134_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u134_s4_p2_m3_1", "代", "dài", "generasi; mewakili"),
            MatchPairItem("u134_s4_p2_m3_2", "一代", "yídài", "satu generasi"),
            MatchPairItem("u134_s4_p2_m3_3", "年代", "niándài", "era, dekade")
        )
    ),

    Exercise(
        id = "u134_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "satu generasi",
        sentenceWithBlank = "一代 (________)",
        targetHanzi = "一代",
        targetPinyin = "yídài",
        correctAnswer = "yidai",
        keyboardKeys = listOf("y", "i", "d", "a", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "一代"
    ),

    Exercise(
        id = "u134_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "era, dekade",
        sentenceWithBlank = "年代 (________)",
        targetHanzi = "年代",
        targetPinyin = "niándài",
        correctAnswer = "niandai",
        keyboardKeys = listOf("n", "i", "a", "d", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "年代"
    ),

    Exercise(
        id = "u134_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "年轻 一代 非常 擅长 使用 互联网。",
        targetPinyin = "Niánqīng yídài fēicháng shàncháng shǐyòng hùliánwǎng.",
        targetTranslation = "Generasi muda sangat mahir menggunakan internet.",
        correctAnswer = "Generasi muda sangat mahir menggunakan internet.",
        audioToSpeak = "年轻一代非常擅长使用互联网。",
        options = listOf(
            "Generasi muda sangat mahir menggunakan internet.",
            "Liburan diperpanjang dua hari karena faktor cuaca.",
            "Setiap tahap kehidupan memiliki keindahan yang berbeda.",
            "Tolong sampaikan salam saya."
        )
    ),

    Exercise(
        id = "u134_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "爷爷 常讲 过去 那个 年代的 故事。",
        targetPinyin = "Yéye chángjiǎng guòqù nàgè niándàide gùshi.",
        targetTranslation = "Kakek sering bercerita tentang masa lalu di era itu.",
        correctAnswer = "Kakek sering bercerita tentang masa lalu di era itu.",
        illustrationRes = 0,
        audioToSpeak = "爷爷常讲过去那个年代的故事。",
        options = listOf(
            "Kakek sering bercerita tentang masa lalu di era itu.",
            "Kehidupan masyarakat biasa makin lama makin baik.",
            "Usaha keras bisa mengubah takdir.",
            "Dokter segera mengoperasi dan menyelamatkan nyawanya."
        )
    ),

    Exercise(
        id = "u134_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Generasi muda sangat mahir menggunakan internet.",
        targetHanzi = "年轻 一代 非常 擅长 使用 互联网。",
        targetPinyin = "Niánqīng yídài fēicháng shàncháng shǐyòng hùliánwǎng.",
        wordChips = listOf("擅长:shàncháng", "互联网。:hùliánwǎng.", "使用:shǐyòng", "一代:yídài", "年轻:Niánqīng", "非常:fēicháng"),
        correctAnswer = "年轻,一代,非常,擅长,使用,互联网。",
        illustrationRes = 0,
        audioToSpeak = "年轻一代非常擅长使用互联网。"
    ),

    Exercise(
        id = "u134_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kakek sering bercerita tentang masa lalu di era itu.",
        targetHanzi = "爷爷 常讲 过去 那个 年代的 故事。",
        targetPinyin = "Yéye chángjiǎng guòqù nàgè niándàide gùshi.",
        wordChips = listOf("年代的:niándàide", "那个:nàgè", "过去:guòqù", "故事。:gùshi.", "常讲:chángjiǎng", "爷爷:Yéye"),
        correctAnswer = "爷爷,常讲,过去,那个,年代的,故事。",
        audioToSpeak = "爷爷常讲过去那个年代的故事。"
    )
)
