package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab147Stage1Part1Exercises = listOf(
    Exercise(
        id = "u147_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个标题很好。",
        targetPinyin = "Zhège biāotí hěn hǎo.",
        targetTranslation = "Judul ini sangat bagus.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("好。:hǎo.", "标题:biāotí", "很:hěn", "这个:Zhège"),
        correctAnswer = "这个,标题,很,好。",
        audioToSpeak = "这个标题很好。"
    ),
    Exercise(
        id = "u147_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们换个话题。",
        targetPinyin = "Wǒmen huàn gè huàtí.",
        targetTranslation = "Kita ganti topik saja.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("换:huàn", "我们:Wǒmen", "个:gè", "话题。:huàtí."),
        correctAnswer = "我们,换,个,话题。",
        audioToSpeak = "我们换个话题。"
    ),
    Exercise(
        id = "u147_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个标题很好。",
        targetPinyin = "Zhège biāotí hěn hǎo.",
        targetTranslation = "Judul ini sangat bagus.",
        sentenceWithBlank = "____ 标题 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "好。:hǎo.", "标题:biāotí", "很:hěn"),
        correctAnswer = "这个,好。",
        audioToSpeak = "这个标题很好。"
    ),
    Exercise(
        id = "u147_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们换个话题。",
        targetPinyin = "Wǒmen huàn gè huàtí.",
        targetTranslation = "Kita ganti topik saja.",
        sentenceWithBlank = "____ 换 个 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "话题。:huàtí.", "换:huàn", "个:gè"),
        correctAnswer = "我们,话题。",
        audioToSpeak = "我们换个话题。"
    ),
    Exercise(
        id = "u147_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "标题",
        targetPinyin = "biāotí",
        targetTranslation = "Judul",
        correctAnswer = "Judul",
        audioToSpeak = "标题",
        pictureOptions = listOf(
            PictureOption("u147_s1_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u147_s1_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u147_s1_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u147_s1_p1_opt1_1", "Judul", "", R.drawable.art_edu_book_chinese, true)
        )
    ),

    Exercise(
        id = "u147_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主题",
        targetPinyin = "zhǔtí",
        targetTranslation = "Tema utama",
        correctAnswer = "Tema utama",
        audioToSpeak = "主题",
        pictureOptions = listOf(
            PictureOption("u147_s1_p1_opt2_1", "Tema utama", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u147_s1_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u147_s1_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u147_s1_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u147_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "话题",
        targetPinyin = "huàtí",
        targetTranslation = "Topik bahasan",
        correctAnswer = "Topik bahasan",
        audioToSpeak = "话题",
        pictureOptions = listOf(
            PictureOption("u147_s1_p1_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u147_s1_p1_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u147_s1_p1_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u147_s1_p1_q3_pc1_opt4", "Topik bahasan", "", R.drawable.art_body_mouth, true)
        )
    ),
    Exercise(
        id = "u147_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u147_s1_p1_m3_1", "标题", "biāotí", "Judul"),
            MatchPairItem("u147_s1_p1_m3_2", "主题", "zhǔtí", "Tema utama"),
            MatchPairItem("u147_s1_p1_m3_3", "话题", "huàtí", "Topik bahasan")
        )
    ),

    Exercise(
        id = "u147_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Judul",
        sentenceWithBlank = "标题 (________)",
        targetHanzi = "标题",
        targetPinyin = "biāotí",
        correctAnswer = "biaoti",
        keyboardKeys = listOf("b", "i", "a", "o", "t", "e", "u", "n", "g", "h", "s", "l"),
        audioToSpeak = "标题"
    ),

    Exercise(
        id = "u147_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tema utama",
        sentenceWithBlank = "主题 (________)",
        targetHanzi = "主题",
        targetPinyin = "zhǔtí",
        correctAnswer = "zhuti",
        keyboardKeys = listOf("z", "h", "u", "t", "i", "a", "e", "o", "n", "g", "s", "l"),
        audioToSpeak = "主题"
    ),

    Exercise(
        id = "u147_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 标题 很 好。",
        targetPinyin = "Zhège biāotí hěn hǎo.",
        targetTranslation = "Judul ini sangat bagus.",
        correctAnswer = "Judul ini sangat bagus.",
        audioToSpeak = "这个标题很好。",
        options = listOf(
            "Judul ini sangat bagus.",
            "Dia suka menulis.",
            "Tolong baca lantang.",
            "Buku ini dicetak dengan sangat jelas."
        )
    ),

    Exercise(
        id = "u147_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 换 个 话题。",
        targetPinyin = "Wǒmen huàn gè huàtí.",
        targetTranslation = "Kita ganti topik saja.",
        correctAnswer = "Kita ganti topik saja.",
        illustrationRes = 0,
        audioToSpeak = "我们换个话题。",
        options = listOf(
            "Kita ganti topik saja.",
            "Buku ini dicetak dengan sangat jelas.",
            "Adik perempuan berlatih menulis Mandarin setiap hari.",
            "Dia pandai mengekspresikan diri."
        )
    ),

    Exercise(
        id = "u147_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Judul ini sangat bagus.",
        targetHanzi = "这个 标题 很 好。",
        targetPinyin = "Zhège biāotí hěn hǎo.",
        wordChips = listOf("好。:hǎo.", "标题:biāotí", "很:hěn", "这个:Zhège"),
        correctAnswer = "这个,标题,很,好。",
        illustrationRes = 0,
        audioToSpeak = "这个标题很好。"
    ),

    Exercise(
        id = "u147_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita ganti topik saja.",
        targetHanzi = "我们 换 个 话题。",
        targetPinyin = "Wǒmen huàn gè huàtí.",
        wordChips = listOf("换:huàn", "我们:Wǒmen", "个:gè", "话题。:huàtí."),
        correctAnswer = "我们,换,个,话题。",
        audioToSpeak = "我们换个话题。"
    )
)

val bab147Stage1Part2Exercises = listOf(
    Exercise(
        id = "u147_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主题",
        targetPinyin = "zhǔtí",
        targetTranslation = "Tema utama",
        correctAnswer = "Tema utama",
        audioToSpeak = "主题",
        pictureOptions = listOf(
            PictureOption("u147_s1_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u147_s1_p2_opt1_1", "Tema utama", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u147_s1_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u147_s1_p2_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u147_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "话题",
        targetPinyin = "huàtí",
        targetTranslation = "Topik bahasan",
        correctAnswer = "Topik bahasan",
        audioToSpeak = "话题",
        pictureOptions = listOf(
            PictureOption("u147_s1_p2_opt2_1", "Topik bahasan", "", R.drawable.art_body_mouth, true),
            PictureOption("u147_s1_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u147_s1_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u147_s1_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u147_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "标题",
        targetPinyin = "biāotí",
        targetTranslation = "Judul",
        correctAnswer = "Judul",
        audioToSpeak = "标题",
        pictureOptions = listOf(
            PictureOption("u147_s1_p2_q3_pc1_opt3", "Judul", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u147_s1_p2_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u147_s1_p2_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u147_s1_p2_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u147_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u147_s1_p2_m3_1", "标题", "biāotí", "Judul"),
            MatchPairItem("u147_s1_p2_m3_2", "主题", "zhǔtí", "Tema utama"),
            MatchPairItem("u147_s1_p2_m3_3", "话题", "huàtí", "Topik bahasan")
        )
    ),

    Exercise(
        id = "u147_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tema utama",
        sentenceWithBlank = "主题 (________)",
        targetHanzi = "主题",
        targetPinyin = "zhǔtí",
        correctAnswer = "zhuti",
        keyboardKeys = listOf("z", "h", "u", "t", "i", "a", "e", "o", "n", "g", "s", "l"),
        audioToSpeak = "主题"
    ),

    Exercise(
        id = "u147_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Topik bahasan",
        sentenceWithBlank = "话题 (________)",
        targetHanzi = "话题",
        targetPinyin = "huàtí",
        correctAnswer = "huati",
        keyboardKeys = listOf("h", "u", "a", "t", "i", "e", "o", "n", "g", "s", "l", "m"),
        audioToSpeak = "话题"
    ),

    Exercise(
        id = "u147_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "文章 的 主题 非常 明确。",
        targetPinyin = "Wénzhāng de zhǔtí fēicháng míngquè.",
        targetTranslation = "Tema artikel ini sangat jelas.",
        correctAnswer = "Tema artikel ini sangat jelas.",
        audioToSpeak = "文章的主题非常明确。",
        options = listOf(
            "Tema artikel ini sangat jelas.",
            "Tolong baca lantang.",
            "Buku ini dicetak dengan sangat jelas.",
            "Adik perempuan berlatih menulis Mandarin setiap hari."
        )
    ),

    Exercise(
        id = "u147_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "大家 正在 讨论 热门 话题。",
        targetPinyin = "Dàjiā zhèngzài tǎolùn rèmén huàtí.",
        targetTranslation = "Semua orang sedang membahas topik hangat.",
        correctAnswer = "Semua orang sedang membahas topik hangat.",
        illustrationRes = 0,
        audioToSpeak = "大家正在讨论热门话题。",
        options = listOf(
            "Semua orang sedang membahas topik hangat.",
            "Adik perempuan berlatih menulis Mandarin setiap hari.",
            "Dia pandai mengekspresikan diri.",
            "Saya berbicara mewakili semua orang."
        )
    ),

    Exercise(
        id = "u147_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tema artikel ini sangat jelas.",
        targetHanzi = "文章 的 主题 非常 明确。",
        targetPinyin = "Wénzhāng de zhǔtí fēicháng míngquè.",
        wordChips = listOf("的:de", "文章:Wénzhāng", "主题:zhǔtí", "非常:fēicháng", "明确。:míngquè."),
        correctAnswer = "文章,的,主题,非常,明确。",
        illustrationRes = 0,
        audioToSpeak = "文章的主题非常明确。"
    ),

    Exercise(
        id = "u147_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua orang sedang membahas topik hangat.",
        targetHanzi = "大家 正在 讨论 热门 话题。",
        targetPinyin = "Dàjiā zhèngzài tǎolùn rèmén huàtí.",
        wordChips = listOf("热门:rèmén", "话题。:huàtí.", "讨论:tǎolùn", "正在:zhèngzài", "大家:Dàjiā"),
        correctAnswer = "大家,正在,讨论,热门,话题。",
        audioToSpeak = "大家正在讨论热门话题。"
    )
)
