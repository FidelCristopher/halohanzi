package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab118Stage3Part1Exercises = listOf(
    Exercise(
        id = "u118_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我早上喝热豆浆。",
        targetPinyin = "Wǒ zǎoshang hē rè dòujiāng.",
        targetTranslation = "Pagi hari saya minum susu kedelai hangat.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("豆浆。:dòujiāng.", "喝:hē", "早上:zǎoshang", "热:rè", "我:Wǒ"),
        correctAnswer = "我,早上,喝,热,豆浆。",
        audioToSpeak = "我早上喝热豆浆。"
    ),
    Exercise(
        id = "u118_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这盘豆腐很好吃。",
        targetPinyin = "Zhè pán dòufu hěn hǎochī.",
        targetTranslation = "Sepiring tahu ini sangat enak.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("豆腐:dòufu", "盘:pán", "好吃。:hǎochī.", "这:Zhè", "很:hěn"),
        correctAnswer = "这,盘,豆腐,很,好吃。",
        audioToSpeak = "这盘豆腐很好吃。"
    ),
    Exercise(
        id = "u118_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我早上喝热豆浆。",
        targetPinyin = "Wǒ zǎoshang hē rè dòujiāng.",
        targetTranslation = "Pagi hari saya minum susu kedelai hangat.",
        sentenceWithBlank = "____ 早上 喝 热 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "豆浆。:dòujiāng.", "喝:hē", "早上:zǎoshang"),
        correctAnswer = "我,豆浆。",
        audioToSpeak = "我早上喝热豆浆。"
    ),
    Exercise(
        id = "u118_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这盘豆腐很好吃。",
        targetPinyin = "Zhè pán dòufu hěn hǎochī.",
        targetTranslation = "Sepiring tahu ini sangat enak.",
        sentenceWithBlank = "____ 盘 豆腐 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "好吃。:hǎochī.", "豆腐:dòufu", "盘:pán"),
        correctAnswer = "这,好吃。",
        audioToSpeak = "这盘豆腐很好吃。"
    ),
    Exercise(
        id = "u118_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "豆腐",
        targetPinyin = "dòufu",
        targetTranslation = "Tahu",
        correctAnswer = "Tahu",
        audioToSpeak = "豆腐",
        pictureOptions = listOf(
            PictureOption("u118_s3_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u118_s3_p1_opt1_1", "Tahu", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u118_s3_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u118_s3_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u118_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "豆浆",
        targetPinyin = "dòujiāng",
        targetTranslation = "Susu kedelai",
        correctAnswer = "Susu kedelai",
        audioToSpeak = "豆浆",
        pictureOptions = listOf(
            PictureOption("u118_s3_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u118_s3_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u118_s3_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u118_s3_p1_opt2_1", "Susu kedelai", "", R.drawable.art_digi_internet, true)
        )
    ),

    Exercise(
        id = "u118_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "油条",
        targetPinyin = "yóutiáo",
        targetTranslation = "Cakwe / adonan goreng",
        correctAnswer = "Cakwe / adonan goreng",
        audioToSpeak = "油条",
        pictureOptions = listOf(
            PictureOption("u118_s3_p1_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u118_s3_p1_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u118_s3_p1_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u118_s3_p1_q3_pc1_opt2", "Cakwe / adonan goreng", "", R.drawable.art_calendar_clock, true)
        )
    ),
    Exercise(
        id = "u118_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u118_s3_p1_m3_1", "豆腐", "dòufu", "Tahu"),
            MatchPairItem("u118_s3_p1_m3_2", "豆浆", "dòujiāng", "Susu kedelai"),
            MatchPairItem("u118_s3_p1_m3_3", "油条", "yóutiáo", "Cakwe / adonan goreng")
        )
    ),

    Exercise(
        id = "u118_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tahu",
        sentenceWithBlank = "豆腐 (________)",
        targetHanzi = "豆腐",
        targetPinyin = "dòufu",
        correctAnswer = "doufu",
        keyboardKeys = listOf("d", "o", "u", "f", "a", "e", "i", "n", "g", "h", "s", "t"),
        audioToSpeak = "豆腐"
    ),

    Exercise(
        id = "u118_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Susu kedelai",
        sentenceWithBlank = "豆浆 (________)",
        targetHanzi = "豆浆",
        targetPinyin = "dòujiāng",
        correctAnswer = "doujiang",
        keyboardKeys = listOf("d", "o", "u", "j", "i", "a", "n", "g", "e", "h", "s", "t"),
        audioToSpeak = "豆浆"
    ),

    Exercise(
        id = "u118_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 早上 喝 热 豆浆。",
        targetPinyin = "Wǒ zǎoshang hē rè dòujiāng.",
        targetTranslation = "Pagi hari saya minum susu kedelai hangat.",
        correctAnswer = "Pagi hari saya minum susu kedelai hangat.",
        audioToSpeak = "我早上喝热豆浆。",
        options = listOf(
            "Pagi hari saya minum susu kedelai hangat.",
            "Musim gugur adalah musim yang baik untuk memanen buah.",
            "Sepiring tahu ini sangat enak.",
            "Ayah suka sarapan cakwe dengan susu kedelai."
        )
    ),

    Exercise(
        id = "u118_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 盘 豆腐 很 好吃。",
        targetPinyin = "Zhè pán dòufu hěn hǎochī.",
        targetTranslation = "Sepiring tahu ini sangat enak.",
        correctAnswer = "Sepiring tahu ini sangat enak.",
        illustrationRes = 0,
        audioToSpeak = "这盘豆腐很好吃。",
        options = listOf(
            "Sepiring tahu ini sangat enak.",
            "Postur tubuhnya sangat bagus.",
            "Penggaris ini panjangnya dua puluh sentimeter.",
            "Usianya kira-kira sekitar tiga puluh tahun."
        )
    ),

    Exercise(
        id = "u118_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pagi hari saya minum susu kedelai hangat.",
        targetHanzi = "我 早上 喝 热 豆浆。",
        targetPinyin = "Wǒ zǎoshang hē rè dòujiāng.",
        wordChips = listOf("豆浆。:dòujiāng.", "喝:hē", "早上:zǎoshang", "热:rè", "我:Wǒ"),
        correctAnswer = "我,早上,喝,热,豆浆。",
        illustrationRes = 0,
        audioToSpeak = "我早上喝热豆浆。"
    ),

    Exercise(
        id = "u118_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sepiring tahu ini sangat enak.",
        targetHanzi = "这 盘 豆腐 很 好吃。",
        targetPinyin = "Zhè pán dòufu hěn hǎochī.",
        wordChips = listOf("豆腐:dòufu", "盘:pán", "好吃。:hǎochī.", "这:Zhè", "很:hěn"),
        correctAnswer = "这,盘,豆腐,很,好吃。",
        audioToSpeak = "这盘豆腐很好吃。"
    )
)

val bab118Stage3Part2Exercises = listOf(
    Exercise(
        id = "u118_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "豆浆",
        targetPinyin = "dòujiāng",
        targetTranslation = "Susu kedelai",
        correctAnswer = "Susu kedelai",
        audioToSpeak = "豆浆",
        pictureOptions = listOf(
            PictureOption("u118_s3_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u118_s3_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u118_s3_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u118_s3_p2_opt1_1", "Susu kedelai", "", R.drawable.art_digi_internet, true)
        )
    ),

    Exercise(
        id = "u118_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "油条",
        targetPinyin = "yóutiáo",
        targetTranslation = "Cakwe / adonan goreng",
        correctAnswer = "Cakwe / adonan goreng",
        audioToSpeak = "油条",
        pictureOptions = listOf(
            PictureOption("u118_s3_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u118_s3_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u118_s3_p2_opt2_1", "Cakwe / adonan goreng", "", R.drawable.art_calendar_clock, true),
            PictureOption("u118_s3_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u118_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "豆腐",
        targetPinyin = "dòufu",
        targetTranslation = "Tahu",
        correctAnswer = "Tahu",
        audioToSpeak = "豆腐",
        pictureOptions = listOf(
            PictureOption("u118_s3_p2_q3_pc1_opt3", "Tahu", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u118_s3_p2_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u118_s3_p2_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u118_s3_p2_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u118_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u118_s3_p2_m3_1", "豆腐", "dòufu", "Tahu"),
            MatchPairItem("u118_s3_p2_m3_2", "豆浆", "dòujiāng", "Susu kedelai"),
            MatchPairItem("u118_s3_p2_m3_3", "油条", "yóutiáo", "Cakwe / adonan goreng")
        )
    ),

    Exercise(
        id = "u118_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Susu kedelai",
        sentenceWithBlank = "豆浆 (________)",
        targetHanzi = "豆浆",
        targetPinyin = "dòujiāng",
        correctAnswer = "doujiang",
        keyboardKeys = listOf("d", "o", "u", "j", "i", "a", "n", "g", "e", "h", "s", "t"),
        audioToSpeak = "豆浆"
    ),

    Exercise(
        id = "u118_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Cakwe / adonan goreng",
        sentenceWithBlank = "油条 (________)",
        targetHanzi = "油条",
        targetPinyin = "yóutiáo",
        correctAnswer = "youtiao",
        keyboardKeys = listOf("y", "o", "u", "t", "i", "a", "e", "n", "g", "h", "s", "l"),
        audioToSpeak = "油条"
    ),

    Exercise(
        id = "u118_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爸爸 早饭 喜欢吃 油条 配 豆浆。",
        targetPinyin = "Bàba zǎofàn xǐhuanchī yóutiáo pèi dòujiāng.",
        targetTranslation = "Ayah suka sarapan cakwe dengan susu kedelai.",
        correctAnswer = "Ayah suka sarapan cakwe dengan susu kedelai.",
        audioToSpeak = "爸爸早饭喜欢吃油条配豆浆。",
        options = listOf(
            "Ayah suka sarapan cakwe dengan susu kedelai.",
            "Pagi hari saya minum susu kedelai hangat.",
            "Sepiring tahu ini sangat enak.",
            "Sup tahu buatan ibu sangat lezat."
        )
    ),

    Exercise(
        id = "u118_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "妈妈 做的 豆腐 汤 非常 美味。",
        targetPinyin = "Māma zuòde dòufu tāng fēicháng měiwèi.",
        targetTranslation = "Sup tahu buatan ibu sangat lezat.",
        correctAnswer = "Sup tahu buatan ibu sangat lezat.",
        illustrationRes = 0,
        audioToSpeak = "妈妈做的豆腐汤非常美味。",
        options = listOf(
            "Sup tahu buatan ibu sangat lezat.",
            "Penggaris ini panjangnya dua puluh sentimeter.",
            "Usianya kira-kira sekitar tiga puluh tahun.",
            "Berlari setiap hari dapat menjaga bentuk tubuh yang baik."
        )
    ),

    Exercise(
        id = "u118_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ayah suka sarapan cakwe dengan susu kedelai.",
        targetHanzi = "爸爸 早饭 喜欢吃 油条 配 豆浆。",
        targetPinyin = "Bàba zǎofàn xǐhuanchī yóutiáo pèi dòujiāng.",
        wordChips = listOf("油条:yóutiáo", "早饭:zǎofàn", "豆浆。:dòujiāng.", "喜欢吃:xǐhuanchī", "配:pèi", "爸爸:Bàba"),
        correctAnswer = "爸爸,早饭,喜欢吃,油条,配,豆浆。",
        illustrationRes = 0,
        audioToSpeak = "爸爸早饭喜欢吃油条配豆浆。"
    ),

    Exercise(
        id = "u118_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sup tahu buatan ibu sangat lezat.",
        targetHanzi = "妈妈 做的 豆腐 汤 非常 美味。",
        targetPinyin = "Māma zuòde dòufu tāng fēicháng měiwèi.",
        wordChips = listOf("做的:zuòde", "非常:fēicháng", "汤:tāng", "妈妈:Māma", "豆腐:dòufu", "美味。:měiwèi."),
        correctAnswer = "妈妈,做的,豆腐,汤,非常,美味。",
        audioToSpeak = "妈妈做的豆腐汤非常美味。"
    )
)
