package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab131Stage5Part1Exercises = listOf(
    Exercise(
        id = "u131_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这双鞋有点紧。",
        targetPinyin = "Zhèshuāng xié yǒudiǎn jǐn.",
        targetTranslation = "Sepatu ini agak sempit.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("紧。:jǐn.", "这双:Zhèshuāng", "有点:yǒudiǎn", "鞋:xié"),
        correctAnswer = "这双,鞋,有点,紧。",
        audioToSpeak = "这双鞋有点紧。"
    ),
    Exercise(
        id = "u131_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这是紧急情况。",
        targetPinyin = "Zhèshì jǐnjí qíngkuàng.",
        targetTranslation = "Ini adalah situasi darurat.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这是:Zhèshì", "紧急:jǐnjí", "情况。:qíngkuàng."),
        correctAnswer = "这是,紧急,情况。",
        audioToSpeak = "这是紧急情况。"
    ),
    Exercise(
        id = "u131_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这双鞋有点紧。",
        targetPinyin = "Zhèshuāng xié yǒudiǎn jǐn.",
        targetTranslation = "Sepatu ini agak sempit.",
        sentenceWithBlank = "____ 鞋 有点 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这双:Zhèshuāng", "紧。:jǐn.", "有点:yǒudiǎn", "鞋:xié"),
        correctAnswer = "这双,紧。",
        audioToSpeak = "这双鞋有点紧。"
    ),
    Exercise(
        id = "u131_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这是紧急情况。",
        targetPinyin = "Zhèshì jǐnjí qíngkuàng.",
        targetTranslation = "Ini adalah situasi darurat.",
        sentenceWithBlank = "____ 紧急 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这是:Zhèshì", "情况。:qíngkuàng.", "紧急:jǐnjí", "紧。:jǐn."),
        correctAnswer = "这是,情况。",
        audioToSpeak = "这是紧急情况。"
    ),
    Exercise(
        id = "u131_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "紧",
        targetPinyin = "jǐn",
        targetTranslation = "ketat, kencang",
        correctAnswer = "ketat, kencang",
        audioToSpeak = "紧",
        pictureOptions = listOf(
            PictureOption("u131_s5_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u131_s5_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u131_s5_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u131_s5_p1_opt1_1", "ketat, kencang", "", R.drawable.art_social_party, true)
        )
    ),

    Exercise(
        id = "u131_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "紧急",
        targetPinyin = "jǐnjí",
        targetTranslation = "mendesak, darurat",
        correctAnswer = "mendesak, darurat",
        audioToSpeak = "紧急",
        pictureOptions = listOf(
            PictureOption("u131_s5_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u131_s5_p1_opt2_1", "mendesak, darurat", "", R.drawable.art_weather_snow, true),
            PictureOption("u131_s5_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u131_s5_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u131_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "紧密",
        targetPinyin = "jǐnmì",
        targetTranslation = "erat, rapat",
        correctAnswer = "erat, rapat",
        audioToSpeak = "紧密",
        pictureOptions = listOf(
            PictureOption("u131_s5_p1_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u131_s5_p1_q3_pc1_opt3", "erat, rapat", "", R.drawable.art_social_discussion, true),
            PictureOption("u131_s5_p1_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u131_s5_p1_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u131_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u131_s5_p1_m3_1", "紧", "jǐn", "ketat, kencang"),
            MatchPairItem("u131_s5_p1_m3_2", "紧急", "jǐnjí", "mendesak, darurat"),
            MatchPairItem("u131_s5_p1_m3_3", "紧密", "jǐnmì", "erat, rapat")
        )
    ),

    Exercise(
        id = "u131_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ketat, kencang",
        sentenceWithBlank = "紧 (________)",
        targetHanzi = "紧",
        targetPinyin = "jǐn",
        correctAnswer = "jin",
        keyboardKeys = listOf("j", "i", "n", "a", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "紧"
    ),

    Exercise(
        id = "u131_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendesak, darurat",
        sentenceWithBlank = "紧急 (________)",
        targetHanzi = "紧急",
        targetPinyin = "jǐnjí",
        correctAnswer = "jinji",
        keyboardKeys = listOf("j", "i", "n", "a", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "紧急"
    ),

    Exercise(
        id = "u131_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这双 鞋 有点 紧。",
        targetPinyin = "Zhèshuāng xié yǒudiǎn jǐn.",
        targetTranslation = "Sepatu ini agak sempit.",
        correctAnswer = "Sepatu ini agak sempit.",
        audioToSpeak = "这双鞋有点紧。",
        options = listOf(
            "Sepatu ini agak sempit.",
            "Dukungan keluarga memberi saya kekuatan yang besar.",
            "Performa saya belakangan sangat baik.",
            "Jangan terlalu memedulikan omongan orang."
        )
    ),

    Exercise(
        id = "u131_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这是 紧急 情况。",
        targetPinyin = "Zhèshì jǐnjí qíngkuàng.",
        targetTranslation = "Ini adalah situasi darurat.",
        correctAnswer = "Ini adalah situasi darurat.",
        illustrationRes = 0,
        audioToSpeak = "这是紧急情况。",
        options = listOf(
            "Ini adalah situasi darurat.",
            "Kerja sama kedua perusahaan kami sangat erat.",
            "Jika ada hal mendesak tolong segera telepon saya.",
            "Pertandingannya sangat sengit."
        )
    ),

    Exercise(
        id = "u131_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sepatu ini agak sempit.",
        targetHanzi = "这双 鞋 有点 紧。",
        targetPinyin = "Zhèshuāng xié yǒudiǎn jǐn.",
        wordChips = listOf("紧。:jǐn.", "这双:Zhèshuāng", "有点:yǒudiǎn", "鞋:xié"),
        correctAnswer = "这双,鞋,有点,紧。",
        illustrationRes = 0,
        audioToSpeak = "这双鞋有点紧。"
    ),

    Exercise(
        id = "u131_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ini adalah situasi darurat.",
        targetHanzi = "这是 紧急 情况。",
        targetPinyin = "Zhèshì jǐnjí qíngkuàng.",
        wordChips = listOf("这是:Zhèshì", "紧急:jǐnjí", "情况。:qíngkuàng."),
        correctAnswer = "这是,紧急,情况。",
        audioToSpeak = "这是紧急情况。"
    )
)

val bab131Stage5Part2Exercises = listOf(
    Exercise(
        id = "u131_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "紧急",
        targetPinyin = "jǐnjí",
        targetTranslation = "mendesak, darurat",
        correctAnswer = "mendesak, darurat",
        audioToSpeak = "紧急",
        pictureOptions = listOf(
            PictureOption("u131_s5_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u131_s5_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u131_s5_p2_opt1_1", "mendesak, darurat", "", R.drawable.art_weather_snow, true),
            PictureOption("u131_s5_p2_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u131_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "紧密",
        targetPinyin = "jǐnmì",
        targetTranslation = "erat, rapat",
        correctAnswer = "erat, rapat",
        audioToSpeak = "紧密",
        pictureOptions = listOf(
            PictureOption("u131_s5_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u131_s5_p2_opt2_1", "erat, rapat", "", R.drawable.art_social_discussion, true),
            PictureOption("u131_s5_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u131_s5_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u131_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "紧",
        targetPinyin = "jǐn",
        targetTranslation = "ketat, kencang",
        correctAnswer = "ketat, kencang",
        audioToSpeak = "紧",
        pictureOptions = listOf(
            PictureOption("u131_s5_p2_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u131_s5_p2_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u131_s5_p2_q3_pc1_opt1", "ketat, kencang", "", R.drawable.art_social_party, true),
            PictureOption("u131_s5_p2_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u131_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u131_s5_p2_m3_1", "紧", "jǐn", "ketat, kencang"),
            MatchPairItem("u131_s5_p2_m3_2", "紧急", "jǐnjí", "mendesak, darurat"),
            MatchPairItem("u131_s5_p2_m3_3", "紧密", "jǐnmì", "erat, rapat")
        )
    ),

    Exercise(
        id = "u131_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendesak, darurat",
        sentenceWithBlank = "紧急 (________)",
        targetHanzi = "紧急",
        targetPinyin = "jǐnjí",
        correctAnswer = "jinji",
        keyboardKeys = listOf("j", "i", "n", "a", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "紧急"
    ),

    Exercise(
        id = "u131_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "erat, rapat",
        sentenceWithBlank = "紧密 (________)",
        targetHanzi = "紧密",
        targetPinyin = "jǐnmì",
        correctAnswer = "jinmi",
        keyboardKeys = listOf("j", "i", "n", "m", "a", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "紧密"
    ),

    Exercise(
        id = "u131_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 两家 公司的 合作 非常 紧密。",
        targetPinyin = "Wǒmen liǎngjiā gōngsīde hézuò fēicháng jǐnmì.",
        targetTranslation = "Kerja sama kedua perusahaan kami sangat erat.",
        correctAnswer = "Kerja sama kedua perusahaan kami sangat erat.",
        audioToSpeak = "我们两家公司的合作非常紧密。",
        options = listOf(
            "Kerja sama kedua perusahaan kami sangat erat.",
            "Performa saya belakangan sangat baik.",
            "Jangan terlalu memedulikan omongan orang.",
            "Kondisi tubuh nenek belakangan sangat stabil."
        )
    ),

    Exercise(
        id = "u131_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "有紧急 事情 请 马上 给我 打电话。",
        targetPinyin = "Yǒujǐnjí shìqing qǐng mǎshàng gěiwǒ dǎdiànhuà.",
        targetTranslation = "Jika ada hal mendesak tolong segera telepon saya.",
        correctAnswer = "Jika ada hal mendesak tolong segera telepon saya.",
        illustrationRes = 0,
        audioToSpeak = "有紧急事情请马上给我打电话。",
        options = listOf(
            "Jika ada hal mendesak tolong segera telepon saya.",
            "Kerja sama kedua perusahaan kami sangat erat.",
            "Pertandingannya sangat sengit.",
            "Ayo cepat manfaatkan waktu untuk berangkat."
        )
    ),

    Exercise(
        id = "u131_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kerja sama kedua perusahaan kami sangat erat.",
        targetHanzi = "我们 两家 公司的 合作 非常 紧密。",
        targetPinyin = "Wǒmen liǎngjiā gōngsīde hézuò fēicháng jǐnmì.",
        wordChips = listOf("我们:Wǒmen", "合作:hézuò", "非常:fēicháng", "两家:liǎngjiā", "紧密。:jǐnmì.", "公司的:gōngsīde"),
        correctAnswer = "我们,两家,公司的,合作,非常,紧密。",
        illustrationRes = 0,
        audioToSpeak = "我们两家公司的合作非常紧密。"
    ),

    Exercise(
        id = "u131_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jika ada hal mendesak tolong segera telepon saya.",
        targetHanzi = "有紧急 事情 请 马上 给我 打电话。",
        targetPinyin = "Yǒujǐnjí shìqing qǐng mǎshàng gěiwǒ dǎdiànhuà.",
        wordChips = listOf("有紧急:Yǒujǐnjí", "打电话。:dǎdiànhuà.", "给我:gěiwǒ", "马上:mǎshàng", "事情:shìqing", "请:qǐng"),
        correctAnswer = "有紧急,事情,请,马上,给我,打电话。",
        audioToSpeak = "有紧急事情请马上给我打电话。"
    )
)
