package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab211Stage1Part1Exercises = listOf(
    Exercise(
        id = "u211_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "来到这座城市一定要品尝当地小吃",
        targetPinyin = "Lái dào zhè zuò chéngshì yídìng yào pǐncháng dāngdì xiǎochī",
        targetTranslation = "Datang ke kota ini wajib mencicipi jajanan lokal.",
        dialogueSpeakerText = "天气太热的时候我通常没什么食欲",
        dialogueSpeakerPinyin = "Tiānqì tài rè de shíhou wǒ tōngcháng méishénme shíyù",
        dialogueBlankIsFirst = true,
        wordChips = listOf("小吃:xiǎochī", "这:zhè", "品尝:pǐncháng", "来:Lái", "当地:dāngdì", "到:dào", "要:yào", "座:zuò", "城市:chéngshì", "一定:yídìng"),
        correctAnswer = "来,到,这,座,城市,一定,要,品尝,当地,小吃",
        audioToSpeak = "来到这座城市一定要品尝当地小吃"
    ),
    Exercise(
        id = "u211_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "天气太热的时候我通常没什么食欲",
        targetPinyin = "Tiānqì tài rè de shíhou wǒ tōngcháng méishénme shíyù",
        targetTranslation = "Saat cuaca terlalu panas saya biasanya kurang nafsu makan.",
        dialogueSpeakerText = "来到这座城市一定要品尝当地小吃",
        dialogueSpeakerPinyin = "Lái dào zhè zuò chéngshì yídìng yào pǐncháng dāngdì xiǎochī",
        dialogueBlankIsFirst = false,
        wordChips = listOf("热:rè", "太:tài", "我:wǒ", "天气:Tiānqì", "通常:tōngcháng", "的:de", "时候:shíhou", "没什么:méishénme", "食欲:shíyù"),
        correctAnswer = "天气,太,热,的,时候,我,通常,没什么,食欲",
        audioToSpeak = "天气太热的时候我通常没什么食欲"
    ),
    Exercise(
        id = "u211_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "来到这座城市一定要品尝当地小吃",
        targetPinyin = "Lái dào zhè zuò chéngshì yídìng yào pǐncháng dāngdì xiǎochī",
        targetTranslation = "Datang ke kota ini wajib mencicipi jajanan lokal.",
        sentenceWithBlank = "____ 到 这 座 城市 一定 要 品尝 当地 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("来:Lái", "小吃:xiǎochī", "这:zhè", "品尝:pǐncháng"),
        correctAnswer = "来,小吃",
        audioToSpeak = "来到这座城市一定要品尝当地小吃"
    ),
    Exercise(
        id = "u211_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "天气太热的时候我通常没什么食欲",
        targetPinyin = "Tiānqì tài rè de shíhou wǒ tōngcháng méishénme shíyù",
        targetTranslation = "Saat cuaca terlalu panas saya biasanya kurang nafsu makan.",
        sentenceWithBlank = "____ 太 热 的 时候 我 通常 没什么 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("天气:Tiānqì", "食欲:shíyù", "热:rè", "太:tài"),
        correctAnswer = "天气,食欲",
        audioToSpeak = "天气太热的时候我通常没什么食欲"
    ),
    Exercise(
        id = "u211_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "品尝",
        targetPinyin = "pǐncháng",
        targetTranslation = "mencicipi / menikmati rasa",
        correctAnswer = "mencicipi / menikmati rasa",
        audioToSpeak = "品尝",
        pictureOptions = listOf(
            PictureOption("u211_s1_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u211_s1_p1_opt1_1", "mencicipi / menikmati rasa", "", R.drawable.art_food_restaurant, true),
            PictureOption("u211_s1_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u211_s1_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u211_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "食欲",
        targetPinyin = "shíyù",
        targetTranslation = "nafsu makan",
        correctAnswer = "nafsu makan",
        audioToSpeak = "食欲",
        pictureOptions = listOf(
            PictureOption("u211_s1_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u211_s1_p1_opt2_1", "nafsu makan", "", R.drawable.art_action_eat, true),
            PictureOption("u211_s1_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u211_s1_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u211_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "味觉",
        targetPinyin = "wèijué",
        targetTranslation = "indra perasa",
        correctAnswer = "indra perasa",
        audioToSpeak = "味觉",
        pictureOptions = listOf(
            PictureOption("u211_s1_p1_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u211_s1_p1_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u211_s1_p1_q3_pc1_opt4", "indra perasa", "", R.drawable.art_food_restaurant, true),
            PictureOption("u211_s1_p1_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u211_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u211_s1_p1_m3_1", "品尝", "pǐncháng", "mencicipi / menikmati rasa"),
            MatchPairItem("u211_s1_p1_m3_2", "食欲", "shíyù", "nafsu makan"),
            MatchPairItem("u211_s1_p1_m3_3", "味觉", "wèijué", "indra perasa")
        )
    ),

    Exercise(
        id = "u211_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mencicipi / menikmati rasa",
        sentenceWithBlank = "品尝 (________)",
        targetHanzi = "品尝",
        targetPinyin = "pǐncháng",
        correctAnswer = "pinchang",
        keyboardKeys = listOf("p", "i", "n", "c", "h", "a", "g", "e", "o", "u", "s", "t"),
        audioToSpeak = "品尝"
    ),

    Exercise(
        id = "u211_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "nafsu makan",
        sentenceWithBlank = "食欲 (________)",
        targetHanzi = "食欲",
        targetPinyin = "shíyù",
        correctAnswer = "shiyu",
        keyboardKeys = listOf("s", "h", "i", "y", "u", "a", "e", "o", "n", "g", "t", "l"),
        audioToSpeak = "食欲"
    ),

    Exercise(
        id = "u211_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "来 到 这 座 城市 一定 要 品尝 当地 小吃",
        targetPinyin = "Lái dào zhè zuò chéngshì yídìng yào pǐncháng dāngdì xiǎochī",
        targetTranslation = "Datang ke kota ini wajib mencicipi jajanan lokal.",
        correctAnswer = "Datang ke kota ini wajib mencicipi jajanan lokal.",
        audioToSpeak = "来到这座城市一定要品尝当地小吃",
        options = listOf(
            "Datang ke kota ini wajib mencicipi jajanan lokal.",
            "Saat menumis sayur tambah sedikit kecap asin rasanya lebih harum.",
            "Herbal ini memiliki aroma segar yang khas.",
            "Setiap pagi buka jendela untuk sirkulasi udara kamar."
        )
    ),

    Exercise(
        id = "u211_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "天气 太 热 的 时候 我 通常 没什么 食欲",
        targetPinyin = "Tiānqì tài rè de shíhou wǒ tōngcháng méishénme shíyù",
        targetTranslation = "Saat cuaca terlalu panas saya biasanya kurang nafsu makan.",
        correctAnswer = "Saat cuaca terlalu panas saya biasanya kurang nafsu makan.",
        illustrationRes = 0,
        audioToSpeak = "天气太热的时候我通常没什么食欲",
        options = listOf(
            "Saat cuaca terlalu panas saya biasanya kurang nafsu makan.",
            "Setiap pagi buka jendela untuk sirkulasi udara kamar.",
            "Taruh sedikit lemon di kulkas bisa menghilangkan bau tak sedap.",
            "Adik memiliki minat sangat kuat terhadap astronomi."
        )
    ),

    Exercise(
        id = "u211_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Datang ke kota ini wajib mencicipi jajanan lokal.",
        targetHanzi = "来 到 这 座 城市 一定 要 品尝 当地 小吃",
        targetPinyin = "Lái dào zhè zuò chéngshì yídìng yào pǐncháng dāngdì xiǎochī",
        wordChips = listOf("小吃:xiǎochī", "这:zhè", "品尝:pǐncháng", "来:Lái", "当地:dāngdì", "到:dào", "要:yào", "座:zuò", "城市:chéngshì", "一定:yídìng"),
        correctAnswer = "来,到,这,座,城市,一定,要,品尝,当地,小吃",
        illustrationRes = 0,
        audioToSpeak = "来到这座城市一定要品尝当地小吃"
    ),

    Exercise(
        id = "u211_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat cuaca terlalu panas saya biasanya kurang nafsu makan.",
        targetHanzi = "天气 太 热 的 时候 我 通常 没什么 食欲",
        targetPinyin = "Tiānqì tài rè de shíhou wǒ tōngcháng méishénme shíyù",
        wordChips = listOf("热:rè", "太:tài", "我:wǒ", "天气:Tiānqì", "通常:tōngcháng", "的:de", "时候:shíhou", "没什么:méishénme", "食欲:shíyù"),
        correctAnswer = "天气,太,热,的,时候,我,通常,没什么,食欲",
        audioToSpeak = "天气太热的时候我通常没什么食欲"
    )
)

val bab211Stage1Part2Exercises = listOf(
    Exercise(
        id = "u211_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "食欲",
        targetPinyin = "shíyù",
        targetTranslation = "nafsu makan",
        correctAnswer = "nafsu makan",
        audioToSpeak = "食欲",
        pictureOptions = listOf(
            PictureOption("u211_s1_p2_opt1_1", "nafsu makan", "", R.drawable.art_action_eat, true),
            PictureOption("u211_s1_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u211_s1_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u211_s1_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u211_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "味觉",
        targetPinyin = "wèijué",
        targetTranslation = "indra perasa",
        correctAnswer = "indra perasa",
        audioToSpeak = "味觉",
        pictureOptions = listOf(
            PictureOption("u211_s1_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u211_s1_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u211_s1_p2_opt2_1", "indra perasa", "", R.drawable.art_food_restaurant, true),
            PictureOption("u211_s1_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u211_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "品尝",
        targetPinyin = "pǐncháng",
        targetTranslation = "mencicipi / menikmati rasa",
        correctAnswer = "mencicipi / menikmati rasa",
        audioToSpeak = "品尝",
        pictureOptions = listOf(
            PictureOption("u211_s1_p2_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u211_s1_p2_q3_pc1_opt2", "mencicipi / menikmati rasa", "", R.drawable.art_food_restaurant, true),
            PictureOption("u211_s1_p2_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u211_s1_p2_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u211_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u211_s1_p2_m3_1", "品尝", "pǐncháng", "mencicipi / menikmati rasa"),
            MatchPairItem("u211_s1_p2_m3_2", "食欲", "shíyù", "nafsu makan"),
            MatchPairItem("u211_s1_p2_m3_3", "味觉", "wèijué", "indra perasa")
        )
    ),

    Exercise(
        id = "u211_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "nafsu makan",
        sentenceWithBlank = "食欲 (________)",
        targetHanzi = "食欲",
        targetPinyin = "shíyù",
        correctAnswer = "shiyu",
        keyboardKeys = listOf("s", "h", "i", "y", "u", "a", "e", "o", "n", "g", "t", "l"),
        audioToSpeak = "食欲"
    ),

    Exercise(
        id = "u211_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "indra perasa",
        sentenceWithBlank = "味觉 (________)",
        targetHanzi = "味觉",
        targetPinyin = "wèijué",
        correctAnswer = "weijue",
        keyboardKeys = listOf("w", "e", "i", "j", "u", "a", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "味觉"
    ),

    Exercise(
        id = "u211_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "重 感冒 时 味觉 往往 会 暂时 变 弱",
        targetPinyin = "Zhòng gǎnmào shí wèijué wǎngwǎng huì zànshí biàn ruò",
        targetTranslation = "Saat flu berat indra perasa sering melemah sementara.",
        correctAnswer = "Saat flu berat indra perasa sering melemah sementara.",
        audioToSpeak = "重感冒时味觉往往会暂时变弱",
        options = listOf(
            "Saat flu berat indra perasa sering melemah sementara.",
            "Herbal ini memiliki aroma segar yang khas.",
            "Setiap pagi buka jendela untuk sirkulasi udara kamar.",
            "Taruh sedikit lemon di kulkas bisa menghilangkan bau tak sedap."
        )
    ),

    Exercise(
        id = "u211_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "欢迎 各位 嘉宾 品尝 我们 新 推出 的 甜点",
        targetPinyin = "Huānyíng gèwèi jiābīn pǐncháng wǒmen xīn tuīchū de tiándiǎn",
        targetTranslation = "Silakan para tamu mencicipi hidangan penutup baru kami.",
        correctAnswer = "Silakan para tamu mencicipi hidangan penutup baru kami.",
        illustrationRes = 0,
        audioToSpeak = "欢迎各位嘉宾品尝我们新推出的甜点",
        options = listOf(
            "Silakan para tamu mencicipi hidangan penutup baru kami.",
            "Taruh sedikit lemon di kulkas bisa menghilangkan bau tak sedap.",
            "Adik memiliki minat sangat kuat terhadap astronomi.",
            "Di kebun bermekaran tulip berwarna cerah."
        )
    ),

    Exercise(
        id = "u211_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat flu berat indra perasa sering melemah sementara.",
        targetHanzi = "重 感冒 时 味觉 往往 会 暂时 变 弱",
        targetPinyin = "Zhòng gǎnmào shí wèijué wǎngwǎng huì zànshí biàn ruò",
        wordChips = listOf("时:shí", "弱:ruò", "感冒:gǎnmào", "暂时:zànshí", "重:Zhòng", "味觉:wèijué", "往往:wǎngwǎng", "会:huì", "变:biàn"),
        correctAnswer = "重,感冒,时,味觉,往往,会,暂时,变,弱",
        illustrationRes = 0,
        audioToSpeak = "重感冒时味觉往往会暂时变弱"
    ),

    Exercise(
        id = "u211_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Silakan para tamu mencicipi hidangan penutup baru kami.",
        targetHanzi = "欢迎 各位 嘉宾 品尝 我们 新 推出 的 甜点",
        targetPinyin = "Huānyíng gèwèi jiābīn pǐncháng wǒmen xīn tuīchū de tiándiǎn",
        wordChips = listOf("品尝:pǐncháng", "甜点:tiándiǎn", "嘉宾:jiābīn", "推出:tuīchū", "新:xīn", "各位:gèwèi", "欢迎:Huānyíng", "的:de", "我们:wǒmen"),
        correctAnswer = "欢迎,各位,嘉宾,品尝,我们,新,推出,的,甜点",
        audioToSpeak = "欢迎各位嘉宾品尝我们新推出的甜点"
    )
)
