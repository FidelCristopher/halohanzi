package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab155Stage6Part1Exercises = listOf(
    Exercise(
        id = "u155_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "公司总部在北京。",
        targetPinyin = "Gōngsī zǒngbù zài Běijīng.",
        targetTranslation = "Kantor pusat perusahaan ada di Beijing.",
        dialogueSpeakerText = "这里总共五十块。",
        dialogueSpeakerPinyin = "Zhèlǐ zǒnggòng wǔshí kuài.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("北京。:Běijīng.", "公司:Gōngsī", "总部:zǒngbù", "在:zài"),
        correctAnswer = "公司,总部,在,北京。",
        audioToSpeak = "公司总部在北京。"
    ),
    Exercise(
        id = "u155_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这里总共五十块。",
        targetPinyin = "Zhèlǐ zǒnggòng wǔshí kuài.",
        targetTranslation = "Di sini totalnya lima puluh yuan.",
        dialogueSpeakerText = "公司总部在北京。",
        dialogueSpeakerPinyin = "Gōngsī zǒngbù zài Běijīng.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这里:Zhèlǐ", "五十:wǔshí", "块。:kuài.", "总共:zǒnggòng"),
        correctAnswer = "这里,总共,五十,块。",
        audioToSpeak = "这里总共五十块。"
    ),
    Exercise(
        id = "u155_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "公司总部在北京。",
        targetPinyin = "Gōngsī zǒngbù zài Běijīng.",
        targetTranslation = "Kantor pusat perusahaan ada di Beijing.",
        sentenceWithBlank = "____ 总部 在 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("公司:Gōngsī", "北京。:Běijīng.", "总部:zǒngbù", "在:zài"),
        correctAnswer = "公司,北京。",
        audioToSpeak = "公司总部在北京。"
    ),
    Exercise(
        id = "u155_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这里总共五十块。",
        targetPinyin = "Zhèlǐ zǒnggòng wǔshí kuài.",
        targetTranslation = "Di sini totalnya lima puluh yuan.",
        sentenceWithBlank = "____ 总共 五十 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这里:Zhèlǐ", "块。:kuài.", "五十:wǔshí", "总共:zǒnggòng"),
        correctAnswer = "这里,块。",
        audioToSpeak = "这里总共五十块。"
    ),
    Exercise(
        id = "u155_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "总部",
        targetPinyin = "zǒngbù",
        targetTranslation = "Kantor pusat / markas besar",
        correctAnswer = "Kantor pusat / markas besar",
        audioToSpeak = "总部",
        pictureOptions = listOf(
            PictureOption("u155_s6_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u155_s6_p1_opt1_1", "Kantor pusat / markas besar", "", R.drawable.art_work_office, true),
            PictureOption("u155_s6_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u155_s6_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u155_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "总统",
        targetPinyin = "zǒngtǒng",
        targetTranslation = "Presiden",
        correctAnswer = "Presiden",
        audioToSpeak = "总统",
        pictureOptions = listOf(
            PictureOption("u155_s6_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u155_s6_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u155_s6_p1_opt2_1", "Presiden", "", R.drawable.art_work_gentleman, true),
            PictureOption("u155_s6_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u155_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "总共",
        targetPinyin = "zǒnggòng",
        targetTranslation = "Seluruhnya / total",
        correctAnswer = "Seluruhnya / total",
        audioToSpeak = "总共",
        pictureOptions = listOf(
            PictureOption("u155_s6_p1_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u155_s6_p1_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u155_s6_p1_q3_pc1_opt3", "Seluruhnya / total", "", R.drawable.art_work_gentleman, true),
            PictureOption("u155_s6_p1_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u155_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u155_s6_p1_m3_1", "总部", "zǒngbù", "Kantor pusat / markas besar"),
            MatchPairItem("u155_s6_p1_m3_2", "总统", "zǒngtǒng", "Presiden"),
            MatchPairItem("u155_s6_p1_m3_3", "总共", "zǒnggòng", "Seluruhnya / total")
        )
    ),

    Exercise(
        id = "u155_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kantor pusat / markas besar",
        sentenceWithBlank = "总部 (________)",
        targetHanzi = "总部",
        targetPinyin = "zǒngbù",
        correctAnswer = "zongbu",
        keyboardKeys = listOf("z", "o", "n", "g", "b", "u", "a", "e", "i", "h", "s", "t"),
        audioToSpeak = "总部"
    ),

    Exercise(
        id = "u155_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Presiden",
        sentenceWithBlank = "总统 (________)",
        targetHanzi = "总统",
        targetPinyin = "zǒngtǒng",
        correctAnswer = "zongtong",
        keyboardKeys = listOf("z", "o", "n", "g", "t", "a", "e", "i", "u", "h", "s", "l"),
        audioToSpeak = "总统"
    ),

    Exercise(
        id = "u155_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "公司 总部 在 北京。",
        targetPinyin = "Gōngsī zǒngbù zài Běijīng.",
        targetTranslation = "Kantor pusat perusahaan ada di Beijing.",
        correctAnswer = "Kantor pusat perusahaan ada di Beijing.",
        audioToSpeak = "公司总部在北京。",
        options = listOf(
            "Kantor pusat perusahaan ada di Beijing.",
            "Hari ini adalah waktu terbaik.",
            "Saat pertunjukan selesai terdengar tepuk tangan.",
            "Dia meraih penghargaan aktor terbaik."
        )
    ),

    Exercise(
        id = "u155_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这里 总共 五十 块。",
        targetPinyin = "Zhèlǐ zǒnggòng wǔshí kuài.",
        targetTranslation = "Di sini totalnya lima puluh yuan.",
        correctAnswer = "Di sini totalnya lima puluh yuan.",
        illustrationRes = 0,
        audioToSpeak = "这里总共五十块。",
        options = listOf(
            "Di sini totalnya lima puluh yuan.",
            "Kantor pusat perusahaan ada di Beijing.",
            "Presiden menyampaikan pidato televisi Tahun Baru.",
            "Kelas kami seluruhnya ada tiga puluh murid."
        )
    ),

    Exercise(
        id = "u155_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kantor pusat perusahaan ada di Beijing.",
        targetHanzi = "公司 总部 在 北京。",
        targetPinyin = "Gōngsī zǒngbù zài Běijīng.",
        wordChips = listOf("北京。:Běijīng.", "公司:Gōngsī", "总部:zǒngbù", "在:zài"),
        correctAnswer = "公司,总部,在,北京。",
        illustrationRes = 0,
        audioToSpeak = "公司总部在北京。"
    ),

    Exercise(
        id = "u155_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di sini totalnya lima puluh yuan.",
        targetHanzi = "这里 总共 五十 块。",
        targetPinyin = "Zhèlǐ zǒnggòng wǔshí kuài.",
        wordChips = listOf("这里:Zhèlǐ", "五十:wǔshí", "块。:kuài.", "总共:zǒnggòng"),
        correctAnswer = "这里,总共,五十,块。",
        audioToSpeak = "这里总共五十块。"
    )
)

val bab155Stage6Part2Exercises = listOf(
    Exercise(
        id = "u155_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "总统",
        targetPinyin = "zǒngtǒng",
        targetTranslation = "Presiden",
        correctAnswer = "Presiden",
        audioToSpeak = "总统",
        pictureOptions = listOf(
            PictureOption("u155_s6_p2_opt1_1", "Presiden", "", R.drawable.art_work_gentleman, true),
            PictureOption("u155_s6_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u155_s6_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u155_s6_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u155_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "总共",
        targetPinyin = "zǒnggòng",
        targetTranslation = "Seluruhnya / total",
        correctAnswer = "Seluruhnya / total",
        audioToSpeak = "总共",
        pictureOptions = listOf(
            PictureOption("u155_s6_p2_opt2_1", "Seluruhnya / total", "", R.drawable.art_work_gentleman, true),
            PictureOption("u155_s6_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u155_s6_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u155_s6_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u155_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "总部",
        targetPinyin = "zǒngbù",
        targetTranslation = "Kantor pusat / markas besar",
        correctAnswer = "Kantor pusat / markas besar",
        audioToSpeak = "总部",
        pictureOptions = listOf(
            PictureOption("u155_s6_p2_q3_pc1_opt4", "Kantor pusat / markas besar", "", R.drawable.art_work_office, true),
            PictureOption("u155_s6_p2_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u155_s6_p2_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u155_s6_p2_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u155_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u155_s6_p2_m3_1", "总部", "zǒngbù", "Kantor pusat / markas besar"),
            MatchPairItem("u155_s6_p2_m3_2", "总统", "zǒngtǒng", "Presiden"),
            MatchPairItem("u155_s6_p2_m3_3", "总共", "zǒnggòng", "Seluruhnya / total")
        )
    ),

    Exercise(
        id = "u155_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Presiden",
        sentenceWithBlank = "总统 (________)",
        targetHanzi = "总统",
        targetPinyin = "zǒngtǒng",
        correctAnswer = "zongtong",
        keyboardKeys = listOf("z", "o", "n", "g", "t", "a", "e", "i", "u", "h", "s", "l"),
        audioToSpeak = "总统"
    ),

    Exercise(
        id = "u155_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Seluruhnya / total",
        sentenceWithBlank = "总共 (________)",
        targetHanzi = "总共",
        targetPinyin = "zǒnggòng",
        correctAnswer = "zonggong",
        keyboardKeys = listOf("z", "o", "n", "g", "a", "e", "i", "u", "h", "s", "t", "l"),
        audioToSpeak = "总共"
    ),

    Exercise(
        id = "u155_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "总统 发表 了 新年 电视 讲话。",
        targetPinyin = "Zǒngtǒng fābiǎo le xīnnián diànshì jiǎnghuà.",
        targetTranslation = "Presiden menyampaikan pidato televisi Tahun Baru.",
        correctAnswer = "Presiden menyampaikan pidato televisi Tahun Baru.",
        audioToSpeak = "总统发表了新年电视讲话。",
        options = listOf(
            "Presiden menyampaikan pidato televisi Tahun Baru.",
            "Saat pertunjukan selesai terdengar tepuk tangan.",
            "Dia meraih penghargaan aktor terbaik.",
            "Harus meningkatkan kemampuan diri sendiri."
        )
    ),

    Exercise(
        id = "u155_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们班 总共 有 三十 名 学生。",
        targetPinyin = "Wǒmenbān zǒnggòng yǒu sānshí míng xuéshēng.",
        targetTranslation = "Kelas kami seluruhnya ada tiga puluh murid.",
        correctAnswer = "Kelas kami seluruhnya ada tiga puluh murid.",
        illustrationRes = 0,
        audioToSpeak = "我们班总共有三十名学生。",
        options = listOf(
            "Kelas kami seluruhnya ada tiga puluh murid.",
            "Di sini totalnya lima puluh yuan.",
            "Presiden menyampaikan pidato televisi Tahun Baru.",
            "Kesehatan adalah harta yang tak ternilai."
        )
    ),

    Exercise(
        id = "u155_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Presiden menyampaikan pidato televisi Tahun Baru.",
        targetHanzi = "总统 发表 了 新年 电视 讲话。",
        targetPinyin = "Zǒngtǒng fābiǎo le xīnnián diànshì jiǎnghuà.",
        wordChips = listOf("新年:xīnnián", "发表:fābiǎo", "了:le", "电视:diànshì", "总统:Zǒngtǒng", "讲话。:jiǎnghuà."),
        correctAnswer = "总统,发表,了,新年,电视,讲话。",
        illustrationRes = 0,
        audioToSpeak = "总统发表了新年电视讲话。"
    ),

    Exercise(
        id = "u155_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kelas kami seluruhnya ada tiga puluh murid.",
        targetHanzi = "我们班 总共 有 三十 名 学生。",
        targetPinyin = "Wǒmenbān zǒnggòng yǒu sānshí míng xuéshēng.",
        wordChips = listOf("总共:zǒnggòng", "名:míng", "有:yǒu", "学生。:xuéshēng.", "我们班:Wǒmenbān", "三十:sānshí"),
        correctAnswer = "我们班,总共,有,三十,名,学生。",
        audioToSpeak = "我们班总共有三十名学生。"
    )
)
