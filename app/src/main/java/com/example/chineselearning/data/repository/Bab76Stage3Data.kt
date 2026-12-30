package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab76Stage3Part1Exercises = listOf(
    Exercise(
        id = "u76_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我收到一条短信。",
        targetPinyin = "Wǒ shōudào yìtiáo duǎnxìn.",
        targetTranslation = "Saya menerima sebuah pesan singkat.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("一条:yìtiáo", "我:Wǒ", "收到:shōudào", "短信。:duǎnxìn."),
        correctAnswer = "我,收到,一条,短信。",
        audioToSpeak = "我收到一条短信。"
    ),
    Exercise(
        id = "u76_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这是好消息！",
        targetPinyin = "Zhè shì hǎo xiāoxi!",
        targetTranslation = "Ini berita bagus!",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("消息！:xiāoxi!", "好:hǎo", "是:shì", "这:Zhè"),
        correctAnswer = "这,是,好,消息！",
        audioToSpeak = "这是好消息！"
    ),
    Exercise(
        id = "u76_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我收到一条短信。",
        targetPinyin = "Wǒ shōudào yìtiáo duǎnxìn.",
        targetTranslation = "Saya menerima sebuah pesan singkat.",
        sentenceWithBlank = "____ 收到 一条 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "短信。:duǎnxìn.", "一条:yìtiáo", "收到:shōudào"),
        correctAnswer = "我,短信。",
        audioToSpeak = "我收到一条短信。"
    ),
    Exercise(
        id = "u76_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这是好消息！",
        targetPinyin = "Zhè shì hǎo xiāoxi!",
        targetTranslation = "Ini berita bagus!",
        sentenceWithBlank = "____ 是 好 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "消息！:xiāoxi!", "好:hǎo", "是:shì"),
        correctAnswer = "这,消息！",
        audioToSpeak = "这是好消息！"
    ),
    Exercise(
        id = "u76_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "短信",
        targetPinyin = "duǎnxìn",
        targetTranslation = "Pesan singkat / SMS",
        correctAnswer = "Pesan singkat / SMS",
        audioToSpeak = "短信",
        pictureOptions = listOf(
            PictureOption("u76_s3_p1_opt1_1", "Pesan singkat / SMS", "", R.drawable.art_rel_care, true),
            PictureOption("u76_s3_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u76_s3_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u76_s3_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u76_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "消息",
        targetPinyin = "xiāoxi",
        targetTranslation = "Berita / pesan",
        correctAnswer = "Berita / pesan",
        audioToSpeak = "消息",
        pictureOptions = listOf(
            PictureOption("u76_s3_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u76_s3_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u76_s3_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u76_s3_p1_opt2_1", "Berita / pesan", "", R.drawable.art_weather_snow, true)
        )
    ),

    Exercise(
        id = "u76_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "信息",
        targetPinyin = "xìnxī",
        targetTranslation = "Informasi / pesan",
        correctAnswer = "Informasi / pesan",
        audioToSpeak = "信息",
        pictureOptions = listOf(
            PictureOption("u76_s3_p1_q3_pc1_opt1", "Informasi / pesan", "", R.drawable.art_rel_care, true),
            PictureOption("u76_s3_p1_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u76_s3_p1_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u76_s3_p1_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u76_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u76_s3_p1_m3_1", "短信", "duǎnxìn", "Pesan singkat / SMS"),
            MatchPairItem("u76_s3_p1_m3_2", "消息", "xiāoxi", "Berita / pesan"),
            MatchPairItem("u76_s3_p1_m3_3", "信息", "xìnxī", "Informasi / pesan")
        )
    ),

    Exercise(
        id = "u76_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pesan singkat / SMS",
        sentenceWithBlank = "短信 (________)",
        targetHanzi = "短信",
        targetPinyin = "duǎnxìn",
        correctAnswer = "duanxin",
        keyboardKeys = listOf("d", "u", "a", "n", "x", "i", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "短信"
    ),

    Exercise(
        id = "u76_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berita / pesan",
        sentenceWithBlank = "消息 (________)",
        targetHanzi = "消息",
        targetPinyin = "xiāoxi",
        correctAnswer = "xiaoxi",
        keyboardKeys = listOf("x", "i", "a", "o", "e", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "消息"
    ),

    Exercise(
        id = "u76_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 收到 一条 短信。",
        targetPinyin = "Wǒ shōudào yìtiáo duǎnxìn.",
        targetTranslation = "Saya menerima sebuah pesan singkat.",
        correctAnswer = "Saya menerima sebuah pesan singkat.",
        audioToSpeak = "我收到一条短信。",
        options = listOf(
            "Saya menerima sebuah pesan singkat.",
            "Banyak anak muda suka belanja secara daring.",
            "Ini berita bagus!",
            "Silakan tulis informasi pribadimu."
        )
    ),

    Exercise(
        id = "u76_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 是 好 消息！",
        targetPinyin = "Zhè shì hǎo xiāoxi!",
        targetTranslation = "Ini berita bagus!",
        correctAnswer = "Ini berita bagus!",
        illustrationRes = 0,
        audioToSpeak = "这是好消息！",
        options = listOf(
            "Ini berita bagus!",
            "Di sini tidak ada sinyal.",
            "Saya sedang menonton video.",
            "Guru memberi kami banyak bahan belajar."
        )
    ),

    Exercise(
        id = "u76_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya menerima sebuah pesan singkat.",
        targetHanzi = "我 收到 一条 短信。",
        targetPinyin = "Wǒ shōudào yìtiáo duǎnxìn.",
        wordChips = listOf("一条:yìtiáo", "我:Wǒ", "收到:shōudào", "短信。:duǎnxìn."),
        correctAnswer = "我,收到,一条,短信。",
        illustrationRes = 0,
        audioToSpeak = "我收到一条短信。"
    ),

    Exercise(
        id = "u76_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ini berita bagus!",
        targetHanzi = "这 是 好 消息！",
        targetPinyin = "Zhè shì hǎo xiāoxi!",
        wordChips = listOf("消息！:xiāoxi!", "好:hǎo", "是:shì", "这:Zhè"),
        correctAnswer = "这,是,好,消息！",
        audioToSpeak = "这是好消息！"
    )
)

val bab76Stage3Part2Exercises = listOf(
    Exercise(
        id = "u76_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "消息",
        targetPinyin = "xiāoxi",
        targetTranslation = "Berita / pesan",
        correctAnswer = "Berita / pesan",
        audioToSpeak = "消息",
        pictureOptions = listOf(
            PictureOption("u76_s3_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u76_s3_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u76_s3_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u76_s3_p2_opt1_1", "Berita / pesan", "", R.drawable.art_weather_snow, true)
        )
    ),

    Exercise(
        id = "u76_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "信息",
        targetPinyin = "xìnxī",
        targetTranslation = "Informasi / pesan",
        correctAnswer = "Informasi / pesan",
        audioToSpeak = "信息",
        pictureOptions = listOf(
            PictureOption("u76_s3_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u76_s3_p2_opt2_1", "Informasi / pesan", "", R.drawable.art_rel_care, true),
            PictureOption("u76_s3_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u76_s3_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u76_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "短信",
        targetPinyin = "duǎnxìn",
        targetTranslation = "Pesan singkat / SMS",
        correctAnswer = "Pesan singkat / SMS",
        audioToSpeak = "短信",
        pictureOptions = listOf(
            PictureOption("u76_s3_p2_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u76_s3_p2_q3_pc1_opt1", "Pesan singkat / SMS", "", R.drawable.art_rel_care, true),
            PictureOption("u76_s3_p2_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u76_s3_p2_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u76_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u76_s3_p2_m3_1", "短信", "duǎnxìn", "Pesan singkat / SMS"),
            MatchPairItem("u76_s3_p2_m3_2", "消息", "xiāoxi", "Berita / pesan"),
            MatchPairItem("u76_s3_p2_m3_3", "信息", "xìnxī", "Informasi / pesan")
        )
    ),

    Exercise(
        id = "u76_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berita / pesan",
        sentenceWithBlank = "消息 (________)",
        targetHanzi = "消息",
        targetPinyin = "xiāoxi",
        correctAnswer = "xiaoxi",
        keyboardKeys = listOf("x", "i", "a", "o", "e", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "消息"
    ),

    Exercise(
        id = "u76_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Informasi / pesan",
        sentenceWithBlank = "信息 (________)",
        targetHanzi = "信息",
        targetPinyin = "xìnxī",
        correctAnswer = "xinxi",
        keyboardKeys = listOf("x", "i", "n", "a", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "信息"
    ),

    Exercise(
        id = "u76_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 写 你的 个人 信息。",
        targetPinyin = "Qǐng xiě nǐde gèrén xìnxī.",
        targetTranslation = "Silakan tulis informasi pribadimu.",
        correctAnswer = "Silakan tulis informasi pribadimu.",
        audioToSpeak = "请写你的个人信息。",
        options = listOf(
            "Silakan tulis informasi pribadimu.",
            "Saya menerima sebuah pesan singkat.",
            "Ini berita bagus!",
            "Dia mengirim pesan singkat kepada saya."
        )
    ),

    Exercise(
        id = "u76_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 给 我 发 了 短信。",
        targetPinyin = "Tā gěi wǒ fā le duǎnxìn.",
        targetTranslation = "Dia mengirim pesan singkat kepada saya.",
        correctAnswer = "Dia mengirim pesan singkat kepada saya.",
        illustrationRes = 0,
        audioToSpeak = "他给我发了短信。",
        options = listOf(
            "Dia mengirim pesan singkat kepada saya.",
            "Saya sedang menonton video.",
            "Guru memberi kami banyak bahan belajar.",
            "Sinyal ponsel di tempat ini kurang bagus."
        )
    ),

    Exercise(
        id = "u76_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Silakan tulis informasi pribadimu.",
        targetHanzi = "请 写 你的 个人 信息。",
        targetPinyin = "Qǐng xiě nǐde gèrén xìnxī.",
        wordChips = listOf("个人:gèrén", "请:Qǐng", "信息。:xìnxī.", "写:xiě", "你的:nǐde"),
        correctAnswer = "请,写,你的,个人,信息。",
        illustrationRes = 0,
        audioToSpeak = "请写你的个人信息。"
    ),

    Exercise(
        id = "u76_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia mengirim pesan singkat kepada saya.",
        targetHanzi = "他 给 我 发 了 短信。",
        targetPinyin = "Tā gěi wǒ fā le duǎnxìn.",
        wordChips = listOf("他:Tā", "我:wǒ", "短信。:duǎnxìn.", "给:gěi", "了:le", "发:fā"),
        correctAnswer = "他,给,我,发,了,短信。",
        audioToSpeak = "他给我发了短信。"
    )
)
