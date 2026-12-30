package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab222Stage5Part1Exercises = listOf(
    Exercise(
        id = "u222_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "春节前超市正在大量采购年货",
        targetPinyin = "Chūnjié qián chāoshì zhèngzài dàliàng cǎigòu niánhuò",
        targetTranslation = "Menjelang Imlek supermarket melakukan pengadaan barang besar-besaran.",
        dialogueSpeakerText = "经理采纳了我们团队提出的优化建议",
        dialogueSpeakerPinyin = "Jīnglǐ cǎinà le wǒmen tuánduì tíchū de yōuhuà jiànyì",
        dialogueBlankIsFirst = true,
        wordChips = listOf("大量:dàliàng", "超市:chāoshì", "采购:cǎigòu", "前:qián", "正在:zhèngzài", "春节:Chūnjié", "年货:niánhuò"),
        correctAnswer = "春节,前,超市,正在,大量,采购,年货",
        audioToSpeak = "春节前超市正在大量采购年货"
    ),
    Exercise(
        id = "u222_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "经理采纳了我们团队提出的优化建议",
        targetPinyin = "Jīnglǐ cǎinà le wǒmen tuánduì tíchū de yōuhuà jiànyì",
        targetTranslation = "Manajer menerima saran perbaikan yang diajukan tim kami.",
        dialogueSpeakerText = "春节前超市正在大量采购年货",
        dialogueSpeakerPinyin = "Chūnjié qián chāoshì zhèngzài dàliàng cǎigòu niánhuò",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我们:wǒmen", "建议:jiànyì", "优化:yōuhuà", "的:de", "了:le", "团队:tuánduì", "提出:tíchū", "采纳:cǎinà", "经理:Jīnglǐ"),
        correctAnswer = "经理,采纳,了,我们,团队,提出,的,优化,建议",
        audioToSpeak = "经理采纳了我们团队提出的优化建议"
    ),
    Exercise(
        id = "u222_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "春节前超市正在大量采购年货",
        targetPinyin = "Chūnjié qián chāoshì zhèngzài dàliàng cǎigòu niánhuò",
        targetTranslation = "Menjelang Imlek supermarket melakukan pengadaan barang besar-besaran.",
        sentenceWithBlank = "____ 前 超市 正在 大量 采购 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("春节:Chūnjié", "年货:niánhuò", "大量:dàliàng", "超市:chāoshì"),
        correctAnswer = "春节,年货",
        audioToSpeak = "春节前超市正在大量采购年货"
    ),
    Exercise(
        id = "u222_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "经理采纳了我们团队提出的优化建议",
        targetPinyin = "Jīnglǐ cǎinà le wǒmen tuánduì tíchū de yōuhuà jiànyì",
        targetTranslation = "Manajer menerima saran perbaikan yang diajukan tim kami.",
        sentenceWithBlank = "____ 采纳 了 我们 团队 提出 的 优化 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("经理:Jīnglǐ", "建议:jiànyì", "我们:wǒmen", "优化:yōuhuà"),
        correctAnswer = "经理,建议",
        audioToSpeak = "经理采纳了我们团队提出的优化建议"
    ),
    Exercise(
        id = "u222_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "采购",
        targetPinyin = "cǎigòu",
        targetTranslation = "pengadaan / belanja borongan",
        correctAnswer = "pengadaan / belanja borongan",
        audioToSpeak = "采购",
        pictureOptions = listOf(
            PictureOption("u222_s5_p1_opt1_1", "pengadaan / belanja borongan", "", R.drawable.art_yuan_currency, true),
            PictureOption("u222_s5_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u222_s5_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u222_s5_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u222_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "采纳",
        targetPinyin = "cǎinà",
        targetTranslation = "menerima",
        correctAnswer = "menerima",
        audioToSpeak = "采纳",
        pictureOptions = listOf(
            PictureOption("u222_s5_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u222_s5_p1_opt2_1", "menerima", "", R.drawable.art_etq_gift, true),
            PictureOption("u222_s5_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u222_s5_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u222_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "储蓄",
        targetPinyin = "chǔxù",
        targetTranslation = "tabungan / menabung",
        correctAnswer = "tabungan / menabung",
        audioToSpeak = "储蓄",
        pictureOptions = listOf(
            PictureOption("u222_s5_p1_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u222_s5_p1_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u222_s5_p1_q3_pc1_opt1", "tabungan / menabung", "", R.drawable.art_yuan_currency, true),
            PictureOption("u222_s5_p1_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u222_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u222_s5_p1_m3_1", "采购", "cǎigòu", "pengadaan / belanja borongan"),
            MatchPairItem("u222_s5_p1_m3_2", "采纳", "cǎinà", "menerima"),
            MatchPairItem("u222_s5_p1_m3_3", "储蓄", "chǔxù", "tabungan / menabung")
        )
    ),

    Exercise(
        id = "u222_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pengadaan / belanja borongan",
        sentenceWithBlank = "采购 (________)",
        targetHanzi = "采购",
        targetPinyin = "cǎigòu",
        correctAnswer = "caigou",
        keyboardKeys = listOf("c", "a", "i", "g", "o", "u", "e", "n", "h", "s", "t", "l"),
        audioToSpeak = "采购"
    ),

    Exercise(
        id = "u222_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menerima",
        sentenceWithBlank = "采纳 (________)",
        targetHanzi = "采纳",
        targetPinyin = "cǎinà",
        correctAnswer = "caina",
        keyboardKeys = listOf("c", "a", "i", "n", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "采纳"
    ),

    Exercise(
        id = "u222_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "春节 前 超市 正在 大量 采购 年货",
        targetPinyin = "Chūnjié qián chāoshì zhèngzài dàliàng cǎigòu niánhuò",
        targetTranslation = "Menjelang Imlek supermarket melakukan pengadaan barang besar-besaran.",
        correctAnswer = "Menjelang Imlek supermarket melakukan pengadaan barang besar-besaran.",
        audioToSpeak = "春节前超市正在大量采购年货",
        options = listOf(
            "Menjelang Imlek supermarket melakukan pengadaan barang besar-besaran.",
            "Dia selalu penuh energi positif membuat orang merasa hangat.",
            "Minyak bumi adalah bahan baku dasar sangat penting bagi industri modern.",
            "Ilmuwan sedang mengembangkan bahan bakar pesawat lebih ramah lingkungan."
        )
    ),

    Exercise(
        id = "u222_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "经理 采纳 了 我们 团队 提出 的 优化 建议",
        targetPinyin = "Jīnglǐ cǎinà le wǒmen tuánduì tíchū de yōuhuà jiànyì",
        targetTranslation = "Manajer menerima saran perbaikan yang diajukan tim kami.",
        correctAnswer = "Manajer menerima saran perbaikan yang diajukan tim kami.",
        illustrationRes = 0,
        audioToSpeak = "经理采纳了我们团队提出的优化建议",
        options = listOf(
            "Manajer menerima saran perbaikan yang diajukan tim kami.",
            "Membentuk kebiasaan menabung rutin setiap bulan sangat penting.",
            "Terima kasih atas masukan berharga Anda, sudah kami terima.",
            "Banyak inspirasi seni hebat bersumber dari kehidupan sehari-hari."
        )
    ),

    Exercise(
        id = "u222_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menjelang Imlek supermarket melakukan pengadaan barang besar-besaran.",
        targetHanzi = "春节 前 超市 正在 大量 采购 年货",
        targetPinyin = "Chūnjié qián chāoshì zhèngzài dàliàng cǎigòu niánhuò",
        wordChips = listOf("大量:dàliàng", "超市:chāoshì", "采购:cǎigòu", "前:qián", "正在:zhèngzài", "春节:Chūnjié", "年货:niánhuò"),
        correctAnswer = "春节,前,超市,正在,大量,采购,年货",
        illustrationRes = 0,
        audioToSpeak = "春节前超市正在大量采购年货"
    ),

    Exercise(
        id = "u222_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Manajer menerima saran perbaikan yang diajukan tim kami.",
        targetHanzi = "经理 采纳 了 我们 团队 提出 的 优化 建议",
        targetPinyin = "Jīnglǐ cǎinà le wǒmen tuánduì tíchū de yōuhuà jiànyì",
        wordChips = listOf("我们:wǒmen", "建议:jiànyì", "优化:yōuhuà", "的:de", "了:le", "团队:tuánduì", "提出:tíchū", "采纳:cǎinà", "经理:Jīnglǐ"),
        correctAnswer = "经理,采纳,了,我们,团队,提出,的,优化,建议",
        audioToSpeak = "经理采纳了我们团队提出的优化建议"
    )
)

val bab222Stage5Part2Exercises = listOf(
    Exercise(
        id = "u222_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "采纳",
        targetPinyin = "cǎinà",
        targetTranslation = "menerima",
        correctAnswer = "menerima",
        audioToSpeak = "采纳",
        pictureOptions = listOf(
            PictureOption("u222_s5_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u222_s5_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u222_s5_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u222_s5_p2_opt1_1", "menerima", "", R.drawable.art_etq_gift, true)
        )
    ),

    Exercise(
        id = "u222_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "储蓄",
        targetPinyin = "chǔxù",
        targetTranslation = "tabungan / menabung",
        correctAnswer = "tabungan / menabung",
        audioToSpeak = "储蓄",
        pictureOptions = listOf(
            PictureOption("u222_s5_p2_opt2_1", "tabungan / menabung", "", R.drawable.art_yuan_currency, true),
            PictureOption("u222_s5_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u222_s5_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u222_s5_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u222_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "采购",
        targetPinyin = "cǎigòu",
        targetTranslation = "pengadaan / belanja borongan",
        correctAnswer = "pengadaan / belanja borongan",
        audioToSpeak = "采购",
        pictureOptions = listOf(
            PictureOption("u222_s5_p2_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u222_s5_p2_q3_pc1_opt3", "pengadaan / belanja borongan", "", R.drawable.art_yuan_currency, true),
            PictureOption("u222_s5_p2_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u222_s5_p2_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u222_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u222_s5_p2_m3_1", "采购", "cǎigòu", "pengadaan / belanja borongan"),
            MatchPairItem("u222_s5_p2_m3_2", "采纳", "cǎinà", "menerima"),
            MatchPairItem("u222_s5_p2_m3_3", "储蓄", "chǔxù", "tabungan / menabung")
        )
    ),

    Exercise(
        id = "u222_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menerima",
        sentenceWithBlank = "采纳 (________)",
        targetHanzi = "采纳",
        targetPinyin = "cǎinà",
        correctAnswer = "caina",
        keyboardKeys = listOf("c", "a", "i", "n", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "采纳"
    ),

    Exercise(
        id = "u222_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tabungan / menabung",
        sentenceWithBlank = "储蓄 (________)",
        targetHanzi = "储蓄",
        targetPinyin = "chǔxù",
        correctAnswer = "chuxu",
        keyboardKeys = listOf("c", "h", "u", "x", "a", "e", "i", "o", "n", "g", "s", "t"),
        audioToSpeak = "储蓄"
    ),

    Exercise(
        id = "u222_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "养成 每 月 定期 储蓄 的 习惯 很 重要",
        targetPinyin = "Yǎngchéng měi yuè dìngqī chǔxù de xíguàn hěn zhòngyào",
        targetTranslation = "Membentuk kebiasaan menabung rutin setiap bulan sangat penting.",
        correctAnswer = "Membentuk kebiasaan menabung rutin setiap bulan sangat penting.",
        audioToSpeak = "养成每月定期储蓄的习惯很重要",
        options = listOf(
            "Membentuk kebiasaan menabung rutin setiap bulan sangat penting.",
            "Minyak bumi adalah bahan baku dasar sangat penting bagi industri modern.",
            "Ilmuwan sedang mengembangkan bahan bakar pesawat lebih ramah lingkungan.",
            "Saya menaruh satu powerbank cadangan di dalam ransel."
        )
    ),

    Exercise(
        id = "u222_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "谢谢 您 的 宝贵 意见 我们 已经 认真 采纳",
        targetPinyin = "Xièxie nín de bǎoguì yìjiàn wǒmen yǐjīng rènzhēn cǎinà",
        targetTranslation = "Terima kasih atas masukan berharga Anda, sudah kami terima.",
        correctAnswer = "Terima kasih atas masukan berharga Anda, sudah kami terima.",
        illustrationRes = 0,
        audioToSpeak = "谢谢您的宝贵意见我们已经认真采纳",
        options = listOf(
            "Terima kasih atas masukan berharga Anda, sudah kami terima.",
            "Membentuk kebiasaan menabung rutin setiap bulan sangat penting.",
            "Banyak inspirasi seni hebat bersumber dari kehidupan sehari-hari.",
            "Tahun ini pemerintah memperbesar intensitas dukungan inovasi teknologi."
        )
    ),

    Exercise(
        id = "u222_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Membentuk kebiasaan menabung rutin setiap bulan sangat penting.",
        targetHanzi = "养成 每 月 定期 储蓄 的 习惯 很 重要",
        targetPinyin = "Yǎngchéng měi yuè dìngqī chǔxù de xíguàn hěn zhòngyào",
        wordChips = listOf("很:hěn", "定期:dìngqī", "每:měi", "重要:zhòngyào", "月:yuè", "的:de", "储蓄:chǔxù", "习惯:xíguàn", "养成:Yǎngchéng"),
        correctAnswer = "养成,每,月,定期,储蓄,的,习惯,很,重要",
        illustrationRes = 0,
        audioToSpeak = "养成每月定期储蓄的习惯很重要"
    ),

    Exercise(
        id = "u222_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Terima kasih atas masukan berharga Anda, sudah kami terima.",
        targetHanzi = "谢谢 您 的 宝贵 意见 我们 已经 认真 采纳",
        targetPinyin = "Xièxie nín de bǎoguì yìjiàn wǒmen yǐjīng rènzhēn cǎinà",
        wordChips = listOf("我们:wǒmen", "采纳:cǎinà", "您:nín", "意见:yìjiàn", "的:de", "认真:rènzhēn", "已经:yǐjīng", "宝贵:bǎoguì", "谢谢:Xièxie"),
        correctAnswer = "谢谢,您,的,宝贵,意见,我们,已经,认真,采纳",
        audioToSpeak = "谢谢您的宝贵意见我们已经认真采纳"
    )
)
