package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab115Stage1Part1Exercises = listOf(
    Exercise(
        id = "u115_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我喜欢这种风格。",
        targetPinyin = "Wǒ xǐhuan zhèzhǒng fēnggé.",
        targetTranslation = "Aku suka gaya seperti ini.",
        dialogueSpeakerText = "我也很喜欢！",
        dialogueSpeakerPinyin = "Wǒ yě hěn xǐhuan!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我:Wǒ", "风格。:fēnggé.", "喜欢:xǐhuan", "这种:zhèzhǒng"),
        correctAnswer = "我,喜欢,这种,风格。",
        audioToSpeak = "我喜欢这种风格。"
    ),
    Exercise(
        id = "u115_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这件衣服样式新。",
        targetPinyin = "Zhè jiàn yīfu yàngshì xīn.",
        targetTranslation = "Model baju ini baru.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("样式:yàngshì", "新。:xīn.", "衣服:yīfu", "这:Zhè", "件:jiàn"),
        correctAnswer = "这,件,衣服,样式,新。",
        audioToSpeak = "这件衣服样式新。"
    ),
    Exercise(
        id = "u115_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我喜欢这种风格。",
        targetPinyin = "Wǒ xǐhuan zhèzhǒng fēnggé.",
        targetTranslation = "Aku suka gaya seperti ini.",
        sentenceWithBlank = "____ 喜欢 这种 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "风格。:fēnggé.", "喜欢:xǐhuan", "这种:zhèzhǒng"),
        correctAnswer = "我,风格。",
        audioToSpeak = "我喜欢这种风格。"
    ),
    Exercise(
        id = "u115_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这件衣服样式新。",
        targetPinyin = "Zhè jiàn yīfu yàngshì xīn.",
        targetTranslation = "Model baju ini baru.",
        sentenceWithBlank = "____ 件 衣服 样式 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "新。:xīn.", "样式:yàngshì", "衣服:yīfu"),
        correctAnswer = "这,新。",
        audioToSpeak = "这件衣服样式新。"
    ),
    Exercise(
        id = "u115_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "风格",
        targetPinyin = "fēnggé",
        targetTranslation = "Gaya khas",
        correctAnswer = "Gaya khas",
        audioToSpeak = "风格",
        pictureOptions = listOf(
            PictureOption("u115_s1_p1_opt1_1", "Gaya khas", "", R.drawable.art_weather_sunny, true),
            PictureOption("u115_s1_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u115_s1_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u115_s1_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u115_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "样式",
        targetPinyin = "yàngshì",
        targetTranslation = "Model / corak",
        correctAnswer = "Model / corak",
        audioToSpeak = "样式",
        pictureOptions = listOf(
            PictureOption("u115_s1_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u115_s1_p1_opt2_1", "Model / corak", "", R.drawable.art_hobby_painting, true),
            PictureOption("u115_s1_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u115_s1_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u115_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "式",
        targetPinyin = "shì",
        targetTranslation = "Gaya / tipe",
        correctAnswer = "Gaya / tipe",
        audioToSpeak = "式",
        pictureOptions = listOf(
            PictureOption("u115_s1_p1_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u115_s1_p1_q3_pc1_opt4", "Gaya / tipe", "", R.drawable.art_log_question, true),
            PictureOption("u115_s1_p1_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u115_s1_p1_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u115_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u115_s1_p1_m3_1", "风格", "fēnggé", "Gaya khas"),
            MatchPairItem("u115_s1_p1_m3_2", "样式", "yàngshì", "Model / corak"),
            MatchPairItem("u115_s1_p1_m3_3", "式", "shì", "Gaya / tipe")
        )
    ),

    Exercise(
        id = "u115_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Gaya khas",
        sentenceWithBlank = "风格 (________)",
        targetHanzi = "风格",
        targetPinyin = "fēnggé",
        correctAnswer = "fengge",
        keyboardKeys = listOf("f", "e", "n", "g", "a", "i", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "风格"
    ),

    Exercise(
        id = "u115_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Model / corak",
        sentenceWithBlank = "样式 (________)",
        targetHanzi = "样式",
        targetPinyin = "yàngshì",
        correctAnswer = "yangshi",
        keyboardKeys = listOf("y", "a", "n", "g", "s", "h", "i", "e", "o", "u", "t", "l"),
        audioToSpeak = "样式"
    ),

    Exercise(
        id = "u115_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 喜欢 这种 风格。",
        targetPinyin = "Wǒ xǐhuan zhèzhǒng fēnggé.",
        targetTranslation = "Aku suka gaya seperti ini.",
        correctAnswer = "Aku suka gaya seperti ini.",
        audioToSpeak = "我喜欢这种风格。",
        options = listOf(
            "Aku suka gaya seperti ini.",
            "Harus menjaga pola pikir yang baik.",
            "Dia sangat memperhatikan citra diri.",
            "Pria itu adalah tetangga baru kami."
        )
    ),

    Exercise(
        id = "u115_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 件 衣服 样式 新。",
        targetPinyin = "Zhè jiàn yīfu yàngshì xīn.",
        targetTranslation = "Model baju ini baru.",
        correctAnswer = "Model baju ini baru.",
        illustrationRes = 0,
        audioToSpeak = "这件衣服样式新。",
        options = listOf(
            "Model baju ini baru.",
            "Pria itu adalah tetangga baru kami.",
            "Saat ujian jagalah sikap mental yang santai.",
            "Panjang meja ini dua meter."
        )
    ),

    Exercise(
        id = "u115_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Aku suka gaya seperti ini.",
        targetHanzi = "我 喜欢 这种 风格。",
        targetPinyin = "Wǒ xǐhuan zhèzhǒng fēnggé.",
        wordChips = listOf("我:Wǒ", "风格。:fēnggé.", "喜欢:xǐhuan", "这种:zhèzhǒng"),
        correctAnswer = "我,喜欢,这种,风格。",
        illustrationRes = 0,
        audioToSpeak = "我喜欢这种风格。"
    ),

    Exercise(
        id = "u115_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Model baju ini baru.",
        targetHanzi = "这 件 衣服 样式 新。",
        targetPinyin = "Zhè jiàn yīfu yàngshì xīn.",
        wordChips = listOf("样式:yàngshì", "新。:xīn.", "衣服:yīfu", "这:Zhè", "件:jiàn"),
        correctAnswer = "这,件,衣服,样式,新。",
        audioToSpeak = "这件衣服样式新。"
    )
)

val bab115Stage1Part2Exercises = listOf(
    Exercise(
        id = "u115_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "样式",
        targetPinyin = "yàngshì",
        targetTranslation = "Model / corak",
        correctAnswer = "Model / corak",
        audioToSpeak = "样式",
        pictureOptions = listOf(
            PictureOption("u115_s1_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u115_s1_p2_opt1_1", "Model / corak", "", R.drawable.art_hobby_painting, true),
            PictureOption("u115_s1_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u115_s1_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u115_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "式",
        targetPinyin = "shì",
        targetTranslation = "Gaya / tipe",
        correctAnswer = "Gaya / tipe",
        audioToSpeak = "式",
        pictureOptions = listOf(
            PictureOption("u115_s1_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u115_s1_p2_opt2_1", "Gaya / tipe", "", R.drawable.art_log_question, true),
            PictureOption("u115_s1_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u115_s1_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u115_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "风格",
        targetPinyin = "fēnggé",
        targetTranslation = "Gaya khas",
        correctAnswer = "Gaya khas",
        audioToSpeak = "风格",
        pictureOptions = listOf(
            PictureOption("u115_s1_p2_q3_pc1_opt4", "Gaya khas", "", R.drawable.art_weather_sunny, true),
            PictureOption("u115_s1_p2_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u115_s1_p2_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u115_s1_p2_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u115_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u115_s1_p2_m3_1", "风格", "fēnggé", "Gaya khas"),
            MatchPairItem("u115_s1_p2_m3_2", "样式", "yàngshì", "Model / corak"),
            MatchPairItem("u115_s1_p2_m3_3", "式", "shì", "Gaya / tipe")
        )
    ),

    Exercise(
        id = "u115_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Model / corak",
        sentenceWithBlank = "样式 (________)",
        targetHanzi = "样式",
        targetPinyin = "yàngshì",
        correctAnswer = "yangshi",
        keyboardKeys = listOf("y", "a", "n", "g", "s", "h", "i", "e", "o", "u", "t", "l"),
        audioToSpeak = "样式"
    ),

    Exercise(
        id = "u115_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Gaya / tipe",
        sentenceWithBlank = "式 (________)",
        targetHanzi = "式",
        targetPinyin = "shì",
        correctAnswer = "shi",
        keyboardKeys = listOf("s", "h", "i", "a", "e", "o", "u", "n", "g", "t", "l", "m"),
        audioToSpeak = "式"
    ),

    Exercise(
        id = "u115_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 很 喜欢 吃 中式 早饭。",
        targetPinyin = "Wǒmen hěn xǐhuan chī Zhōngshì zǎofàn.",
        targetTranslation = "Kami sangat suka makan sarapan bergaya Tiongkok.",
        correctAnswer = "Kami sangat suka makan sarapan bergaya Tiongkok.",
        audioToSpeak = "我们很喜欢吃中式早饭。",
        options = listOf(
            "Kami sangat suka makan sarapan bergaya Tiongkok.",
            "Dia sangat memperhatikan citra diri.",
            "Pria itu adalah tetangga baru kami.",
            "Saat ujian jagalah sikap mental yang santai."
        )
    ),

    Exercise(
        id = "u115_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这家 咖啡馆 的 风格 很 特别。",
        targetPinyin = "Zhèjiā kāfēiguǎn de fēnggé hěn tèbié.",
        targetTranslation = "Gaya kafe ini sangat istimewa.",
        correctAnswer = "Gaya kafe ini sangat istimewa.",
        illustrationRes = 0,
        audioToSpeak = "这家咖啡馆的风格很特别。",
        options = listOf(
            "Gaya kafe ini sangat istimewa.",
            "Saat ujian jagalah sikap mental yang santai.",
            "Panjang meja ini dua meter.",
            "Tolong ukur lebarnya sebentar."
        )
    ),

    Exercise(
        id = "u115_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami sangat suka makan sarapan bergaya Tiongkok.",
        targetHanzi = "我们 很 喜欢 吃 中式 早饭。",
        targetPinyin = "Wǒmen hěn xǐhuan chī Zhōngshì zǎofàn.",
        wordChips = listOf("很:hěn", "早饭。:zǎofàn.", "我们:Wǒmen", "吃:chī", "喜欢:xǐhuan", "中式:Zhōngshì"),
        correctAnswer = "我们,很,喜欢,吃,中式,早饭。",
        illustrationRes = 0,
        audioToSpeak = "我们很喜欢吃中式早饭。"
    ),

    Exercise(
        id = "u115_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Gaya kafe ini sangat istimewa.",
        targetHanzi = "这家 咖啡馆 的 风格 很 特别。",
        targetPinyin = "Zhèjiā kāfēiguǎn de fēnggé hěn tèbié.",
        wordChips = listOf("咖啡馆:kāfēiguǎn", "很:hěn", "风格:fēnggé", "的:de", "这家:Zhèjiā", "特别。:tèbié."),
        correctAnswer = "这家,咖啡馆,的,风格,很,特别。",
        audioToSpeak = "这家咖啡馆的风格很特别。"
    )
)
