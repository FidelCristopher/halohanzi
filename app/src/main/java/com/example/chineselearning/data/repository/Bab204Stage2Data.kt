package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab204Stage2Part1Exercises = listOf(
    Exercise(
        id = "u204_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "开幕仪式将在明天上午九点举行",
        targetPinyin = "Kāimù yíshì jiāng zài míngtiān shàngwǔ jiǔ diǎn jǔxíng",
        targetTranslation = "Upacara pembukaan akan diadakan besok pukul sembilan pagi.",
        dialogueSpeakerText = "父母专程来参加我的毕业典礼",
        dialogueSpeakerPinyin = "Fùmǔ zhuānchéng lái cānjiā wǒ de bìyè diǎnlǐ",
        dialogueBlankIsFirst = true,
        wordChips = listOf("开幕:Kāimù", "上午:shàngwǔ", "将:jiāng", "点:diǎn", "举行:jǔxíng", "明天:míngtiān", "仪式:yíshì", "在:zài", "九:jiǔ"),
        correctAnswer = "开幕,仪式,将,在,明天,上午,九,点,举行",
        audioToSpeak = "开幕仪式将在明天上午九点举行"
    ),
    Exercise(
        id = "u204_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "父母专程来参加我的毕业典礼",
        targetPinyin = "Fùmǔ zhuānchéng lái cānjiā wǒ de bìyè diǎnlǐ",
        targetTranslation = "Orang tua khusus datang menghadiri upacara wisuda saya.",
        dialogueSpeakerText = "开幕仪式将在明天上午九点举行",
        dialogueSpeakerPinyin = "Kāimù yíshì jiāng zài míngtiān shàngwǔ jiǔ diǎn jǔxíng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("典礼:diǎnlǐ", "来:lái", "我:wǒ", "父母:Fùmǔ", "专程:zhuānchéng", "的:de", "参加:cānjiā", "毕业:bìyè"),
        correctAnswer = "父母,专程,来,参加,我,的,毕业,典礼",
        audioToSpeak = "父母专程来参加我的毕业典礼"
    ),
    Exercise(
        id = "u204_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "开幕仪式将在明天上午九点举行",
        targetPinyin = "Kāimù yíshì jiāng zài míngtiān shàngwǔ jiǔ diǎn jǔxíng",
        targetTranslation = "Upacara pembukaan akan diadakan besok pukul sembilan pagi.",
        sentenceWithBlank = "____ 仪式 将 在 明天 上午 九 点 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("开幕:Kāimù", "举行:jǔxíng", "上午:shàngwǔ", "将:jiāng"),
        correctAnswer = "开幕,举行",
        audioToSpeak = "开幕仪式将在明天上午九点举行"
    ),
    Exercise(
        id = "u204_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "父母专程来参加我的毕业典礼",
        targetPinyin = "Fùmǔ zhuānchéng lái cānjiā wǒ de bìyè diǎnlǐ",
        targetTranslation = "Orang tua khusus datang menghadiri upacara wisuda saya.",
        sentenceWithBlank = "____ 专程 来 参加 我 的 毕业 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("父母:Fùmǔ", "典礼:diǎnlǐ", "来:lái", "我:wǒ"),
        correctAnswer = "父母,典礼",
        audioToSpeak = "父母专程来参加我的毕业典礼"
    ),
    Exercise(
        id = "u204_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "仪式",
        targetPinyin = "yíshì",
        targetTranslation = "upacara / ritual",
        correctAnswer = "upacara / ritual",
        audioToSpeak = "仪式",
        pictureOptions = listOf(
            PictureOption("u204_s2_p1_opt1_1", "upacara / ritual", "", R.drawable.art_hobby_painting, true),
            PictureOption("u204_s2_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u204_s2_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u204_s2_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u204_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "典礼",
        targetPinyin = "diǎnlǐ",
        targetTranslation = "upacara resmi / seremoni",
        correctAnswer = "upacara resmi / seremoni",
        audioToSpeak = "典礼",
        pictureOptions = listOf(
            PictureOption("u204_s2_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u204_s2_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u204_s2_p1_opt2_1", "upacara resmi / seremoni", "", R.drawable.art_hobby_painting, true),
            PictureOption("u204_s2_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u204_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "吉祥",
        targetPinyin = "jíxiáng",
        targetTranslation = "membawa keberuntungan / baik",
        correctAnswer = "membawa keberuntungan / baik",
        audioToSpeak = "吉祥",
        pictureOptions = listOf(
            PictureOption("u204_s2_p1_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u204_s2_p1_q3_pc1_opt2", "membawa keberuntungan / baik", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u204_s2_p1_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u204_s2_p1_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u204_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u204_s2_p1_m3_1", "仪式", "yíshì", "upacara / ritual"),
            MatchPairItem("u204_s2_p1_m3_2", "典礼", "diǎnlǐ", "upacara resmi / seremoni"),
            MatchPairItem("u204_s2_p1_m3_3", "吉祥", "jíxiáng", "membawa keberuntungan / baik")
        )
    ),

    Exercise(
        id = "u204_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "upacara / ritual",
        sentenceWithBlank = "仪式 (________)",
        targetHanzi = "仪式",
        targetPinyin = "yíshì",
        correctAnswer = "yishi",
        keyboardKeys = listOf("y", "i", "s", "h", "a", "e", "o", "u", "n", "g", "t", "l"),
        audioToSpeak = "仪式"
    ),

    Exercise(
        id = "u204_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "upacara resmi / seremoni",
        sentenceWithBlank = "典礼 (________)",
        targetHanzi = "典礼",
        targetPinyin = "diǎnlǐ",
        correctAnswer = "dianli",
        keyboardKeys = listOf("d", "i", "a", "n", "l", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "典礼"
    ),

    Exercise(
        id = "u204_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "开幕 仪式 将 在 明天 上午 九 点 举行",
        targetPinyin = "Kāimù yíshì jiāng zài míngtiān shàngwǔ jiǔ diǎn jǔxíng",
        targetTranslation = "Upacara pembukaan akan diadakan besok pukul sembilan pagi.",
        correctAnswer = "Upacara pembukaan akan diadakan besok pukul sembilan pagi.",
        audioToSpeak = "开幕仪式将在明天上午九点举行",
        options = listOf(
            "Upacara pembukaan akan diadakan besok pukul sembilan pagi.",
            "Warna merah dalam budaya Tionghoa melambangkan keberuntungan.",
            "Hidup membutuhkan sedikit nuansa seremonial yang hangat.",
            "Menulis karangan harus menggunakan tanda baca dengan benar."
        )
    ),

    Exercise(
        id = "u204_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "父母 专程 来 参加 我 的 毕业 典礼",
        targetPinyin = "Fùmǔ zhuānchéng lái cānjiā wǒ de bìyè diǎnlǐ",
        targetTranslation = "Orang tua khusus datang menghadiri upacara wisuda saya.",
        correctAnswer = "Orang tua khusus datang menghadiri upacara wisuda saya.",
        illustrationRes = 0,
        audioToSpeak = "父母专程来参加我的毕业典礼",
        options = listOf(
            "Orang tua khusus datang menghadiri upacara wisuda saya.",
            "Dia meraih gelar kehormatan guru teladan.",
            "Di pekan olahraga semua orang meneriakkan slogan lantang.",
            "Panda sudah menjadi simbol budaya pertukaran persahabatan."
        )
    ),

    Exercise(
        id = "u204_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Upacara pembukaan akan diadakan besok pukul sembilan pagi.",
        targetHanzi = "开幕 仪式 将 在 明天 上午 九 点 举行",
        targetPinyin = "Kāimù yíshì jiāng zài míngtiān shàngwǔ jiǔ diǎn jǔxíng",
        wordChips = listOf("开幕:Kāimù", "上午:shàngwǔ", "将:jiāng", "点:diǎn", "举行:jǔxíng", "明天:míngtiān", "仪式:yíshì", "在:zài", "九:jiǔ"),
        correctAnswer = "开幕,仪式,将,在,明天,上午,九,点,举行",
        illustrationRes = 0,
        audioToSpeak = "开幕仪式将在明天上午九点举行"
    ),

    Exercise(
        id = "u204_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Orang tua khusus datang menghadiri upacara wisuda saya.",
        targetHanzi = "父母 专程 来 参加 我 的 毕业 典礼",
        targetPinyin = "Fùmǔ zhuānchéng lái cānjiā wǒ de bìyè diǎnlǐ",
        wordChips = listOf("典礼:diǎnlǐ", "来:lái", "我:wǒ", "父母:Fùmǔ", "专程:zhuānchéng", "的:de", "参加:cānjiā", "毕业:bìyè"),
        correctAnswer = "父母,专程,来,参加,我,的,毕业,典礼",
        audioToSpeak = "父母专程来参加我的毕业典礼"
    )
)

val bab204Stage2Part2Exercises = listOf(
    Exercise(
        id = "u204_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "典礼",
        targetPinyin = "diǎnlǐ",
        targetTranslation = "upacara resmi / seremoni",
        correctAnswer = "upacara resmi / seremoni",
        audioToSpeak = "典礼",
        pictureOptions = listOf(
            PictureOption("u204_s2_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u204_s2_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u204_s2_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u204_s2_p2_opt1_1", "upacara resmi / seremoni", "", R.drawable.art_hobby_painting, true)
        )
    ),

    Exercise(
        id = "u204_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "吉祥",
        targetPinyin = "jíxiáng",
        targetTranslation = "membawa keberuntungan / baik",
        correctAnswer = "membawa keberuntungan / baik",
        audioToSpeak = "吉祥",
        pictureOptions = listOf(
            PictureOption("u204_s2_p2_opt2_1", "membawa keberuntungan / baik", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u204_s2_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u204_s2_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u204_s2_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u204_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "仪式",
        targetPinyin = "yíshì",
        targetTranslation = "upacara / ritual",
        correctAnswer = "upacara / ritual",
        audioToSpeak = "仪式",
        pictureOptions = listOf(
            PictureOption("u204_s2_p2_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u204_s2_p2_q3_pc1_opt3", "upacara / ritual", "", R.drawable.art_hobby_painting, true),
            PictureOption("u204_s2_p2_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u204_s2_p2_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u204_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u204_s2_p2_m3_1", "仪式", "yíshì", "upacara / ritual"),
            MatchPairItem("u204_s2_p2_m3_2", "典礼", "diǎnlǐ", "upacara resmi / seremoni"),
            MatchPairItem("u204_s2_p2_m3_3", "吉祥", "jíxiáng", "membawa keberuntungan / baik")
        )
    ),

    Exercise(
        id = "u204_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "upacara resmi / seremoni",
        sentenceWithBlank = "典礼 (________)",
        targetHanzi = "典礼",
        targetPinyin = "diǎnlǐ",
        correctAnswer = "dianli",
        keyboardKeys = listOf("d", "i", "a", "n", "l", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "典礼"
    ),

    Exercise(
        id = "u204_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membawa keberuntungan / baik",
        sentenceWithBlank = "吉祥 (________)",
        targetHanzi = "吉祥",
        targetPinyin = "jíxiáng",
        correctAnswer = "jixiang",
        keyboardKeys = listOf("j", "i", "x", "a", "n", "g", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "吉祥"
    ),

    Exercise(
        id = "u204_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "红色 在 中国 文化 里 象征 着 吉祥 喜庆",
        targetPinyin = "Hóngsè zài Zhōngguó wénhuà lǐ xiàngzhēng zhe jíxiáng xǐqìng",
        targetTranslation = "Warna merah dalam budaya Tionghoa melambangkan keberuntungan.",
        correctAnswer = "Warna merah dalam budaya Tionghoa melambangkan keberuntungan.",
        audioToSpeak = "红色在中国文化里象征着吉祥喜庆",
        options = listOf(
            "Warna merah dalam budaya Tionghoa melambangkan keberuntungan.",
            "Hidup membutuhkan sedikit nuansa seremonial yang hangat.",
            "Menulis karangan harus menggunakan tanda baca dengan benar.",
            "Dia meraih gelar kehormatan guru teladan."
        )
    ),

    Exercise(
        id = "u204_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "生活 需要 一点 小小 的 仪式 感",
        targetPinyin = "Shēnghuó xūyào yìdiǎn xiǎoxiǎo de yíshì gǎn",
        targetTranslation = "Hidup membutuhkan sedikit nuansa seremonial yang hangat.",
        correctAnswer = "Hidup membutuhkan sedikit nuansa seremonial yang hangat.",
        illustrationRes = 0,
        audioToSpeak = "生活需要一点小小的仪式感",
        options = listOf(
            "Hidup membutuhkan sedikit nuansa seremonial yang hangat.",
            "Di pekan olahraga semua orang meneriakkan slogan lantang.",
            "Panda sudah menjadi simbol budaya pertukaran persahabatan.",
            "Irama lagu ini sangat ceria dan ringan."
        )
    ),

    Exercise(
        id = "u204_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Warna merah dalam budaya Tionghoa melambangkan keberuntungan.",
        targetHanzi = "红色 在 中国 文化 里 象征 着 吉祥 喜庆",
        targetPinyin = "Hóngsè zài Zhōngguó wénhuà lǐ xiàngzhēng zhe jíxiáng xǐqìng",
        wordChips = listOf("着:zhe", "里:lǐ", "中国:Zhōngguó", "在:zài", "吉祥:jíxiáng", "象征:xiàngzhēng", "文化:wénhuà", "红色:Hóngsè", "喜庆:xǐqìng"),
        correctAnswer = "红色,在,中国,文化,里,象征,着,吉祥,喜庆",
        illustrationRes = 0,
        audioToSpeak = "红色在中国文化里象征着吉祥喜庆"
    ),

    Exercise(
        id = "u204_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hidup membutuhkan sedikit nuansa seremonial yang hangat.",
        targetHanzi = "生活 需要 一点 小小 的 仪式 感",
        targetPinyin = "Shēnghuó xūyào yìdiǎn xiǎoxiǎo de yíshì gǎn",
        wordChips = listOf("一点:yìdiǎn", "的:de", "需要:xūyào", "感:gǎn", "小小:xiǎoxiǎo", "生活:Shēnghuó", "仪式:yíshì"),
        correctAnswer = "生活,需要,一点,小小,的,仪式,感",
        audioToSpeak = "生活需要一点小小的仪式感"
    )
)
