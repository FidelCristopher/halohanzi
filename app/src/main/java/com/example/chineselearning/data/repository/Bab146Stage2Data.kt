package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab146Stage2Part1Exercises = listOf(
    Exercise(
        id = "u146_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "明天有讲座。",
        targetPinyin = "Míngtiān yǒu jiǎngzuò.",
        targetTranslation = "Besok ada kuliah umum.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("有:yǒu", "明天:Míngtiān", "讲座。:jiǎngzuò."),
        correctAnswer = "明天,有,讲座。",
        audioToSpeak = "明天有讲座。"
    ),
    Exercise(
        id = "u146_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我在写论文。",
        targetPinyin = "Wǒ zài xiě lùnwén.",
        targetTranslation = "Saya sedang menulis tesis.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("论文。:lùnwén.", "写:xiě", "在:zài", "我:Wǒ"),
        correctAnswer = "我,在,写,论文。",
        audioToSpeak = "我在写论文。"
    ),
    Exercise(
        id = "u146_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "明天有讲座。",
        targetPinyin = "Míngtiān yǒu jiǎngzuò.",
        targetTranslation = "Besok ada kuliah umum.",
        sentenceWithBlank = "____ 有 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("明天:Míngtiān", "讲座。:jiǎngzuò.", "有:yǒu", "论文。:lùnwén."),
        correctAnswer = "明天,讲座。",
        audioToSpeak = "明天有讲座。"
    ),
    Exercise(
        id = "u146_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我在写论文。",
        targetPinyin = "Wǒ zài xiě lùnwén.",
        targetTranslation = "Saya sedang menulis tesis.",
        sentenceWithBlank = "____ 在 写 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "论文。:lùnwén.", "写:xiě", "在:zài"),
        correctAnswer = "我,论文。",
        audioToSpeak = "我在写论文。"
    ),
    Exercise(
        id = "u146_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "讲座",
        targetPinyin = "jiǎngzuò",
        targetTranslation = "Kuliah umum / seminar",
        correctAnswer = "Kuliah umum / seminar",
        audioToSpeak = "讲座",
        pictureOptions = listOf(
            PictureOption("u146_s2_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u146_s2_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u146_s2_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u146_s2_p1_opt1_1", "Kuliah umum / seminar", "", R.drawable.art_edu_classroom, true)
        )
    ),

    Exercise(
        id = "u146_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "论文",
        targetPinyin = "lùnwén",
        targetTranslation = "Tesis / makalah ilmiah",
        correctAnswer = "Tesis / makalah ilmiah",
        audioToSpeak = "论文",
        pictureOptions = listOf(
            PictureOption("u146_s2_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u146_s2_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u146_s2_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u146_s2_p1_opt2_1", "Tesis / makalah ilmiah", "", R.drawable.art_edu_author, true)
        )
    ),

    Exercise(
        id = "u146_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "浏览",
        targetPinyin = "liúlǎn",
        targetTranslation = "Menelusuri / membaca cepat",
        correctAnswer = "Menelusuri / membaca cepat",
        audioToSpeak = "浏览",
        pictureOptions = listOf(
            PictureOption("u146_s2_p1_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u146_s2_p1_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u146_s2_p1_q3_pc1_opt2", "Menelusuri / membaca cepat", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u146_s2_p1_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u146_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u146_s2_p1_m3_1", "讲座", "jiǎngzuò", "Kuliah umum / seminar"),
            MatchPairItem("u146_s2_p1_m3_2", "论文", "lùnwén", "Tesis / makalah ilmiah"),
            MatchPairItem("u146_s2_p1_m3_3", "浏览", "liúlǎn", "Menelusuri / membaca cepat")
        )
    ),

    Exercise(
        id = "u146_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kuliah umum / seminar",
        sentenceWithBlank = "讲座 (________)",
        targetHanzi = "讲座",
        targetPinyin = "jiǎngzuò",
        correctAnswer = "jiangzuo",
        keyboardKeys = listOf("j", "i", "a", "n", "g", "z", "u", "o", "e", "h", "s", "t"),
        audioToSpeak = "讲座"
    ),

    Exercise(
        id = "u146_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tesis / makalah ilmiah",
        sentenceWithBlank = "论文 (________)",
        targetHanzi = "论文",
        targetPinyin = "lùnwén",
        correctAnswer = "lunwen",
        keyboardKeys = listOf("l", "u", "n", "w", "e", "a", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "论文"
    ),

    Exercise(
        id = "u146_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "明天 有 讲座。",
        targetPinyin = "Míngtiān yǒu jiǎngzuò.",
        targetTranslation = "Besok ada kuliah umum.",
        correctAnswer = "Besok ada kuliah umum.",
        audioToSpeak = "明天有讲座。",
        options = listOf(
            "Besok ada kuliah umum.",
            "Dia suka menelusuri situs berita.",
            "Saya pergi mendengarkan sebuah seminar.",
            "Mereka melakukan riset ilmiah."
        )
    ),

    Exercise(
        id = "u146_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 在 写 论文。",
        targetPinyin = "Wǒ zài xiě lùnwén.",
        targetTranslation = "Saya sedang menulis tesis.",
        correctAnswer = "Saya sedang menulis tesis.",
        illustrationRes = 0,
        audioToSpeak = "我在写论文。",
        options = listOf(
            "Saya sedang menulis tesis.",
            "Tim sedang melakukan riset lapangan.",
            "Perusahaan berhasil mengembangkan produk baru.",
            "Kami pergi ke desa untuk riset lapangan."
        )
    ),

    Exercise(
        id = "u146_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Besok ada kuliah umum.",
        targetHanzi = "明天 有 讲座。",
        targetPinyin = "Míngtiān yǒu jiǎngzuò.",
        wordChips = listOf("有:yǒu", "明天:Míngtiān", "讲座。:jiǎngzuò."),
        correctAnswer = "明天,有,讲座。",
        illustrationRes = 0,
        audioToSpeak = "明天有讲座。"
    ),

    Exercise(
        id = "u146_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya sedang menulis tesis.",
        targetHanzi = "我 在 写 论文。",
        targetPinyin = "Wǒ zài xiě lùnwén.",
        wordChips = listOf("论文。:lùnwén.", "写:xiě", "在:zài", "我:Wǒ"),
        correctAnswer = "我,在,写,论文。",
        audioToSpeak = "我在写论文。"
    )
)

val bab146Stage2Part2Exercises = listOf(
    Exercise(
        id = "u146_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "论文",
        targetPinyin = "lùnwén",
        targetTranslation = "Tesis / makalah ilmiah",
        correctAnswer = "Tesis / makalah ilmiah",
        audioToSpeak = "论文",
        pictureOptions = listOf(
            PictureOption("u146_s2_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u146_s2_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u146_s2_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u146_s2_p2_opt1_1", "Tesis / makalah ilmiah", "", R.drawable.art_edu_author, true)
        )
    ),

    Exercise(
        id = "u146_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "浏览",
        targetPinyin = "liúlǎn",
        targetTranslation = "Menelusuri / membaca cepat",
        correctAnswer = "Menelusuri / membaca cepat",
        audioToSpeak = "浏览",
        pictureOptions = listOf(
            PictureOption("u146_s2_p2_opt2_1", "Menelusuri / membaca cepat", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u146_s2_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u146_s2_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u146_s2_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u146_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "讲座",
        targetPinyin = "jiǎngzuò",
        targetTranslation = "Kuliah umum / seminar",
        correctAnswer = "Kuliah umum / seminar",
        audioToSpeak = "讲座",
        pictureOptions = listOf(
            PictureOption("u146_s2_p2_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u146_s2_p2_q3_pc1_opt2", "Kuliah umum / seminar", "", R.drawable.art_edu_classroom, true),
            PictureOption("u146_s2_p2_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u146_s2_p2_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u146_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u146_s2_p2_m3_1", "讲座", "jiǎngzuò", "Kuliah umum / seminar"),
            MatchPairItem("u146_s2_p2_m3_2", "论文", "lùnwén", "Tesis / makalah ilmiah"),
            MatchPairItem("u146_s2_p2_m3_3", "浏览", "liúlǎn", "Menelusuri / membaca cepat")
        )
    ),

    Exercise(
        id = "u146_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tesis / makalah ilmiah",
        sentenceWithBlank = "论文 (________)",
        targetHanzi = "论文",
        targetPinyin = "lùnwén",
        correctAnswer = "lunwen",
        keyboardKeys = listOf("l", "u", "n", "w", "e", "a", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "论文"
    ),

    Exercise(
        id = "u146_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menelusuri / membaca cepat",
        sentenceWithBlank = "浏览 (________)",
        targetHanzi = "浏览",
        targetPinyin = "liúlǎn",
        correctAnswer = "liulan",
        keyboardKeys = listOf("l", "i", "u", "a", "n", "e", "o", "g", "h", "s", "t", "m"),
        audioToSpeak = "浏览"
    ),

    Exercise(
        id = "u146_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 喜欢 浏览 新闻 网站。",
        targetPinyin = "Tā xǐhuan liúlǎn xīnwén wǎngzhàn.",
        targetTranslation = "Dia suka menelusuri situs berita.",
        correctAnswer = "Dia suka menelusuri situs berita.",
        audioToSpeak = "她喜欢浏览新闻网站。",
        options = listOf(
            "Dia suka menelusuri situs berita.",
            "Saya pergi mendengarkan sebuah seminar.",
            "Mereka melakukan riset ilmiah.",
            "Tim sedang melakukan riset lapangan."
        )
    ),

    Exercise(
        id = "u146_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 去 听 了 一场 讲座。",
        targetPinyin = "Wǒ qù tīng le yìchǎng jiǎngzuò.",
        targetTranslation = "Saya pergi mendengarkan sebuah seminar.",
        correctAnswer = "Saya pergi mendengarkan sebuah seminar.",
        illustrationRes = 0,
        audioToSpeak = "我去听了一场讲座。",
        options = listOf(
            "Saya pergi mendengarkan sebuah seminar.",
            "Perusahaan berhasil mengembangkan produk baru.",
            "Kami pergi ke desa untuk riset lapangan.",
            "Dia adalah cendekiawan terkenal."
        )
    ),

    Exercise(
        id = "u146_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia suka menelusuri situs berita.",
        targetHanzi = "她 喜欢 浏览 新闻 网站。",
        targetPinyin = "Tā xǐhuan liúlǎn xīnwén wǎngzhàn.",
        wordChips = listOf("她:Tā", "网站。:wǎngzhàn.", "浏览:liúlǎn", "新闻:xīnwén", "喜欢:xǐhuan"),
        correctAnswer = "她,喜欢,浏览,新闻,网站。",
        illustrationRes = 0,
        audioToSpeak = "她喜欢浏览新闻网站。"
    ),

    Exercise(
        id = "u146_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya pergi mendengarkan sebuah seminar.",
        targetHanzi = "我 去 听 了 一场 讲座。",
        targetPinyin = "Wǒ qù tīng le yìchǎng jiǎngzuò.",
        wordChips = listOf("讲座。:jiǎngzuò.", "听:tīng", "一场:yìchǎng", "去:qù", "我:Wǒ", "了:le"),
        correctAnswer = "我,去,听,了,一场,讲座。",
        audioToSpeak = "我去听了一场讲座。"
    )
)
