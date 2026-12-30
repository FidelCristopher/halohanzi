package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab207Stage5Part1Exercises = listOf(
    Exercise(
        id = "u207_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这次失败对他的打击不小",
        targetPinyin = "Zhè cì shībài duì tā de dǎjī bù xiǎo",
        targetTranslation = "Kegagalan kali ini pukulan yang tidak kecil baginya.",
        dialogueSpeakerText = "新技术让生产效率大幅提升",
        dialogueSpeakerPinyin = "Xīn jìshù ràng shēngchǎn xiàolǜ dàfú tíshēng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("次:cì", "小:xiǎo", "失败:shībài", "的:de", "打击:dǎjī", "对:duì", "他:tā", "这:Zhè", "不:bù"),
        correctAnswer = "这,次,失败,对,他,的,打击,不,小",
        audioToSpeak = "这次失败对他的打击不小"
    ),
    Exercise(
        id = "u207_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "新技术让生产效率大幅提升",
        targetPinyin = "Xīn jìshù ràng shēngchǎn xiàolǜ dàfú tíshēng",
        targetTranslation = "Teknologi baru meningkatkan efisiensi produksi secara drastis.",
        dialogueSpeakerText = "这次失败对他的打击不小",
        dialogueSpeakerPinyin = "Zhè cì shībài duì tā de dǎjī bù xiǎo",
        dialogueBlankIsFirst = false,
        wordChips = listOf("新:Xīn", "大幅:dàfú", "让:ràng", "生产:shēngchǎn", "效率:xiàolǜ", "提升:tíshēng", "技术:jìshù"),
        correctAnswer = "新,技术,让,生产,效率,大幅,提升",
        audioToSpeak = "新技术让生产效率大幅提升"
    ),
    Exercise(
        id = "u207_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这次失败对他的打击不小",
        targetPinyin = "Zhè cì shībài duì tā de dǎjī bù xiǎo",
        targetTranslation = "Kegagalan kali ini pukulan yang tidak kecil baginya.",
        sentenceWithBlank = "____ 次 失败 对 他 的 打击 不 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "小:xiǎo", "次:cì", "失败:shībài"),
        correctAnswer = "这,小",
        audioToSpeak = "这次失败对他的打击不小"
    ),
    Exercise(
        id = "u207_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "新技术让生产效率大幅提升",
        targetPinyin = "Xīn jìshù ràng shēngchǎn xiàolǜ dàfú tíshēng",
        targetTranslation = "Teknologi baru meningkatkan efisiensi produksi secara drastis.",
        sentenceWithBlank = "____ 技术 让 生产 效率 大幅 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("新:Xīn", "提升:tíshēng", "大幅:dàfú", "让:ràng"),
        correctAnswer = "新,提升",
        audioToSpeak = "新技术让生产效率大幅提升"
    ),
    Exercise(
        id = "u207_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "打击",
        targetPinyin = "dǎjī",
        targetTranslation = "pukulan (mental) / menindak",
        correctAnswer = "pukulan (mental) / menindak",
        audioToSpeak = "打击",
        pictureOptions = listOf(
            PictureOption("u207_s5_p1_opt1_1", "pukulan (mental) / menindak", "", R.drawable.art_time_clock, true),
            PictureOption("u207_s5_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u207_s5_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u207_s5_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u207_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大幅",
        targetPinyin = "dàfú",
        targetTranslation = "secara besar-besaran",
        correctAnswer = "secara besar-besaran",
        audioToSpeak = "大幅",
        pictureOptions = listOf(
            PictureOption("u207_s5_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u207_s5_p1_opt2_1", "secara besar-besaran", "", R.drawable.art_work_gentleman, true),
            PictureOption("u207_s5_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u207_s5_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u207_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "恰恰",
        targetPinyin = "qiàqià",
        targetTranslation = "justru / kebetulan tepat",
        correctAnswer = "justru / kebetulan tepat",
        audioToSpeak = "恰恰",
        pictureOptions = listOf(
            PictureOption("u207_s5_p1_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u207_s5_p1_q3_pc1_opt4", "justru / kebetulan tepat", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u207_s5_p1_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u207_s5_p1_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u207_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u207_s5_p1_m3_1", "打击", "dǎjī", "pukulan (mental) / menindak"),
            MatchPairItem("u207_s5_p1_m3_2", "大幅", "dàfú", "secara besar-besaran"),
            MatchPairItem("u207_s5_p1_m3_3", "恰恰", "qiàqià", "justru / kebetulan tepat")
        )
    ),

    Exercise(
        id = "u207_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pukulan (mental) / menindak",
        sentenceWithBlank = "打击 (________)",
        targetHanzi = "打击",
        targetPinyin = "dǎjī",
        correctAnswer = "daji",
        keyboardKeys = listOf("d", "a", "j", "i", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "打击"
    ),

    Exercise(
        id = "u207_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "secara besar-besaran",
        sentenceWithBlank = "大幅 (________)",
        targetHanzi = "大幅",
        targetPinyin = "dàfú",
        correctAnswer = "dafu",
        keyboardKeys = listOf("d", "a", "f", "u", "e", "i", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "大幅"
    ),

    Exercise(
        id = "u207_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 次 失败 对 他 的 打击 不 小",
        targetPinyin = "Zhè cì shībài duì tā de dǎjī bù xiǎo",
        targetTranslation = "Kegagalan kali ini pukulan yang tidak kecil baginya.",
        correctAnswer = "Kegagalan kali ini pukulan yang tidak kecil baginya.",
        audioToSpeak = "这次失败对他的打击不小",
        options = listOf(
            "Kegagalan kali ini pukulan yang tidak kecil baginya.",
            "Hujan berhenti, awan gelap di langit perlahan bubar.",
            "Saat belajar jangan lihat ponsel agar fokus tidak terpecah.",
            "Saat makan anggur bijinya harus dikeluarkan."
        )
    ),

    Exercise(
        id = "u207_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "新 技术 让 生产 效率 大幅 提升",
        targetPinyin = "Xīn jìshù ràng shēngchǎn xiàolǜ dàfú tíshēng",
        targetTranslation = "Teknologi baru meningkatkan efisiensi produksi secara drastis.",
        correctAnswer = "Teknologi baru meningkatkan efisiensi produksi secara drastis.",
        illustrationRes = 0,
        audioToSpeak = "新技术让生产效率大幅提升",
        options = listOf(
            "Teknologi baru meningkatkan efisiensi produksi secara drastis.",
            "Kenyataannya justru berlawanan dengan dugaan semua orang.",
            "Tahun ini harga produk elektronik turun drastis.",
            "Air setelah mendidih akan berubah menjadi gas dan menguap."
        )
    ),

    Exercise(
        id = "u207_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kegagalan kali ini pukulan yang tidak kecil baginya.",
        targetHanzi = "这 次 失败 对 他 的 打击 不 小",
        targetPinyin = "Zhè cì shībài duì tā de dǎjī bù xiǎo",
        wordChips = listOf("次:cì", "小:xiǎo", "失败:shībài", "的:de", "打击:dǎjī", "对:duì", "他:tā", "这:Zhè", "不:bù"),
        correctAnswer = "这,次,失败,对,他,的,打击,不,小",
        illustrationRes = 0,
        audioToSpeak = "这次失败对他的打击不小"
    ),

    Exercise(
        id = "u207_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Teknologi baru meningkatkan efisiensi produksi secara drastis.",
        targetHanzi = "新 技术 让 生产 效率 大幅 提升",
        targetPinyin = "Xīn jìshù ràng shēngchǎn xiàolǜ dàfú tíshēng",
        wordChips = listOf("新:Xīn", "大幅:dàfú", "让:ràng", "生产:shēngchǎn", "效率:xiàolǜ", "提升:tíshēng", "技术:jìshù"),
        correctAnswer = "新,技术,让,生产,效率,大幅,提升",
        audioToSpeak = "新技术让生产效率大幅提升"
    )
)

val bab207Stage5Part2Exercises = listOf(
    Exercise(
        id = "u207_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大幅",
        targetPinyin = "dàfú",
        targetTranslation = "secara besar-besaran",
        correctAnswer = "secara besar-besaran",
        audioToSpeak = "大幅",
        pictureOptions = listOf(
            PictureOption("u207_s5_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u207_s5_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u207_s5_p2_opt1_1", "secara besar-besaran", "", R.drawable.art_work_gentleman, true),
            PictureOption("u207_s5_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u207_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "恰恰",
        targetPinyin = "qiàqià",
        targetTranslation = "justru / kebetulan tepat",
        correctAnswer = "justru / kebetulan tepat",
        audioToSpeak = "恰恰",
        pictureOptions = listOf(
            PictureOption("u207_s5_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u207_s5_p2_opt2_1", "justru / kebetulan tepat", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u207_s5_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u207_s5_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u207_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "打击",
        targetPinyin = "dǎjī",
        targetTranslation = "pukulan (mental) / menindak",
        correctAnswer = "pukulan (mental) / menindak",
        audioToSpeak = "打击",
        pictureOptions = listOf(
            PictureOption("u207_s5_p2_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u207_s5_p2_q3_pc1_opt2", "pukulan (mental) / menindak", "", R.drawable.art_time_clock, true),
            PictureOption("u207_s5_p2_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u207_s5_p2_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u207_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u207_s5_p2_m3_1", "打击", "dǎjī", "pukulan (mental) / menindak"),
            MatchPairItem("u207_s5_p2_m3_2", "大幅", "dàfú", "secara besar-besaran"),
            MatchPairItem("u207_s5_p2_m3_3", "恰恰", "qiàqià", "justru / kebetulan tepat")
        )
    ),

    Exercise(
        id = "u207_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "secara besar-besaran",
        sentenceWithBlank = "大幅 (________)",
        targetHanzi = "大幅",
        targetPinyin = "dàfú",
        correctAnswer = "dafu",
        keyboardKeys = listOf("d", "a", "f", "u", "e", "i", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "大幅"
    ),

    Exercise(
        id = "u207_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "justru / kebetulan tepat",
        sentenceWithBlank = "恰恰 (________)",
        targetHanzi = "恰恰",
        targetPinyin = "qiàqià",
        correctAnswer = "qiaqia",
        keyboardKeys = listOf("q", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "恰恰"
    ),

    Exercise(
        id = "u207_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "事实 恰恰 与 大家 猜测 的 相反",
        targetPinyin = "Shìshí qiàqià yǔ dàjiā cāicè de xiāngfǎn",
        targetTranslation = "Kenyataannya justru berlawanan dengan dugaan semua orang.",
        correctAnswer = "Kenyataannya justru berlawanan dengan dugaan semua orang.",
        audioToSpeak = "事实恰恰与大家猜测的相反",
        options = listOf(
            "Kenyataannya justru berlawanan dengan dugaan semua orang.",
            "Saat belajar jangan lihat ponsel agar fokus tidak terpecah.",
            "Saat makan anggur bijinya harus dikeluarkan.",
            "Dia mabuk laut di kapal, tidak nyaman sampai ingin muntah."
        )
    ),

    Exercise(
        id = "u207_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "今年 电子 产品 的 价格 大幅 下降",
        targetPinyin = "Jīnnián diànzǐ chǎnpǐn de jiàgé dàfú xiàjiàng",
        targetTranslation = "Tahun ini harga produk elektronik turun drastis.",
        correctAnswer = "Tahun ini harga produk elektronik turun drastis.",
        illustrationRes = 0,
        audioToSpeak = "今年电子产品的价格大幅下降",
        options = listOf(
            "Tahun ini harga produk elektronik turun drastis.",
            "Kenyataannya justru berlawanan dengan dugaan semua orang.",
            "Air setelah mendidih akan berubah menjadi gas dan menguap.",
            "Speaker portabel ini volumenya kecil dan praktis dibawa."
        )
    ),

    Exercise(
        id = "u207_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kenyataannya justru berlawanan dengan dugaan semua orang.",
        targetHanzi = "事实 恰恰 与 大家 猜测 的 相反",
        targetPinyin = "Shìshí qiàqià yǔ dàjiā cāicè de xiāngfǎn",
        wordChips = listOf("猜测:cāicè", "恰恰:qiàqià", "与:yǔ", "事实:Shìshí", "的:de", "大家:dàjiā", "相反:xiāngfǎn"),
        correctAnswer = "事实,恰恰,与,大家,猜测,的,相反",
        illustrationRes = 0,
        audioToSpeak = "事实恰恰与大家猜测的相反"
    ),

    Exercise(
        id = "u207_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tahun ini harga produk elektronik turun drastis.",
        targetHanzi = "今年 电子 产品 的 价格 大幅 下降",
        targetPinyin = "Jīnnián diànzǐ chǎnpǐn de jiàgé dàfú xiàjiàng",
        wordChips = listOf("今年:Jīnnián", "大幅:dàfú", "电子:diànzǐ", "下降:xiàjiàng", "产品:chǎnpǐn", "的:de", "价格:jiàgé"),
        correctAnswer = "今年,电子,产品,的,价格,大幅,下降",
        audioToSpeak = "今年电子产品的价格大幅下降"
    )
)
