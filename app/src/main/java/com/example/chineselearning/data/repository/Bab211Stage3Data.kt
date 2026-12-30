package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab211Stage3Part1Exercises = listOf(
    Exercise(
        id = "u211_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "弟弟对天文学抱有非常浓厚的兴趣",
        targetPinyin = "Dìdi duì tiānwénxué bàoyǒu fēicháng nónghòu de xìngqù",
        targetTranslation = "Adik memiliki minat sangat kuat terhadap astronomi.",
        dialogueSpeakerText = "花园里开满了色彩鲜艳的郁金香",
        dialogueSpeakerPinyin = "Huāyuán lǐ kāi mǎn le sècǎi xiānyàn de yùjīnxiāng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("抱有:bàoyǒu", "浓厚:nónghòu", "天文学:tiānwénxué", "的:de", "对:duì", "兴趣:xìngqù", "非常:fēicháng", "弟弟:Dìdi"),
        correctAnswer = "弟弟,对,天文学,抱有,非常,浓厚,的,兴趣",
        audioToSpeak = "弟弟对天文学抱有非常浓厚的兴趣"
    ),
    Exercise(
        id = "u211_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "花园里开满了色彩鲜艳的郁金香",
        targetPinyin = "Huāyuán lǐ kāi mǎn le sècǎi xiānyàn de yùjīnxiāng",
        targetTranslation = "Di kebun bermekaran tulip berwarna cerah.",
        dialogueSpeakerText = "弟弟对天文学抱有非常浓厚的兴趣",
        dialogueSpeakerPinyin = "Dìdi duì tiānwénxué bàoyǒu fēicháng nónghòu de xìngqù",
        dialogueBlankIsFirst = false,
        wordChips = listOf("里:lǐ", "开:kāi", "鲜艳:xiānyàn", "色彩:sècǎi", "郁金香:yùjīnxiāng", "花园:Huāyuán", "满:mǎn", "的:de", "了:le"),
        correctAnswer = "花园,里,开,满,了,色彩,鲜艳,的,郁金香",
        audioToSpeak = "花园里开满了色彩鲜艳的郁金香"
    ),
    Exercise(
        id = "u211_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "弟弟对天文学抱有非常浓厚的兴趣",
        targetPinyin = "Dìdi duì tiānwénxué bàoyǒu fēicháng nónghòu de xìngqù",
        targetTranslation = "Adik memiliki minat sangat kuat terhadap astronomi.",
        sentenceWithBlank = "____ 对 天文学 抱有 非常 浓厚 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("弟弟:Dìdi", "兴趣:xìngqù", "抱有:bàoyǒu", "浓厚:nónghòu"),
        correctAnswer = "弟弟,兴趣",
        audioToSpeak = "弟弟对天文学抱有非常浓厚的兴趣"
    ),
    Exercise(
        id = "u211_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "花园里开满了色彩鲜艳的郁金香",
        targetPinyin = "Huāyuán lǐ kāi mǎn le sècǎi xiānyàn de yùjīnxiāng",
        targetTranslation = "Di kebun bermekaran tulip berwarna cerah.",
        sentenceWithBlank = "____ 里 开 满 了 色彩 鲜艳 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("花园:Huāyuán", "郁金香:yùjīnxiāng", "里:lǐ", "开:kāi"),
        correctAnswer = "花园,郁金香",
        audioToSpeak = "花园里开满了色彩鲜艳的郁金香"
    ),
    Exercise(
        id = "u211_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "浓厚",
        targetPinyin = "nónghòu",
        targetTranslation = "kental",
        correctAnswer = "kental",
        audioToSpeak = "浓厚",
        pictureOptions = listOf(
            PictureOption("u211_s3_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u211_s3_p1_opt1_1", "kental", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u211_s3_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u211_s3_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u211_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "鲜艳",
        targetPinyin = "xiānyàn",
        targetTranslation = "cerah / mencolok warnanya",
        correctAnswer = "cerah / mencolok warnanya",
        audioToSpeak = "鲜艳",
        pictureOptions = listOf(
            PictureOption("u211_s3_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u211_s3_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u211_s3_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u211_s3_p1_opt2_1", "cerah / mencolok warnanya", "", R.drawable.art_hobby_painting, true)
        )
    ),

    Exercise(
        id = "u211_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "鲜明",
        targetPinyin = "xiānmíng",
        targetTranslation = "jelas / kontras / tegas",
        correctAnswer = "jelas / kontras / tegas",
        audioToSpeak = "鲜明",
        pictureOptions = listOf(
            PictureOption("u211_s3_p1_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u211_s3_p1_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u211_s3_p1_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u211_s3_p1_q3_pc1_opt4", "jelas / kontras / tegas", "", R.drawable.art_sun_morning, true)
        )
    ),
    Exercise(
        id = "u211_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u211_s3_p1_m3_1", "浓厚", "nónghòu", "kental"),
            MatchPairItem("u211_s3_p1_m3_2", "鲜艳", "xiānyàn", "cerah / mencolok warnanya"),
            MatchPairItem("u211_s3_p1_m3_3", "鲜明", "xiānmíng", "jelas / kontras / tegas")
        )
    ),

    Exercise(
        id = "u211_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kental",
        sentenceWithBlank = "浓厚 (________)",
        targetHanzi = "浓厚",
        targetPinyin = "nónghòu",
        correctAnswer = "nonghou",
        keyboardKeys = listOf("n", "o", "g", "h", "u", "a", "e", "i", "s", "t", "l", "m"),
        audioToSpeak = "浓厚"
    ),

    Exercise(
        id = "u211_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cerah / mencolok warnanya",
        sentenceWithBlank = "鲜艳 (________)",
        targetHanzi = "鲜艳",
        targetPinyin = "xiānyàn",
        correctAnswer = "xianyan",
        keyboardKeys = listOf("x", "i", "a", "n", "y", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "鲜艳"
    ),

    Exercise(
        id = "u211_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "弟弟 对 天文学 抱有 非常 浓厚 的 兴趣",
        targetPinyin = "Dìdi duì tiānwénxué bàoyǒu fēicháng nónghòu de xìngqù",
        targetTranslation = "Adik memiliki minat sangat kuat terhadap astronomi.",
        correctAnswer = "Adik memiliki minat sangat kuat terhadap astronomi.",
        audioToSpeak = "弟弟对天文学抱有非常浓厚的兴趣",
        options = listOf(
            "Adik memiliki minat sangat kuat terhadap astronomi.",
            "Taruh sedikit lemon di kulkas bisa menghilangkan bau tak sedap.",
            "Di kebun bermekaran tulip berwarna cerah.",
            "Kedua foto ini membentuk kontras yang sangat jelas."
        )
    ),

    Exercise(
        id = "u211_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "花园 里 开 满 了 色彩 鲜艳 的 郁金香",
        targetPinyin = "Huāyuán lǐ kāi mǎn le sècǎi xiānyàn de yùjīnxiāng",
        targetTranslation = "Di kebun bermekaran tulip berwarna cerah.",
        correctAnswer = "Di kebun bermekaran tulip berwarna cerah.",
        illustrationRes = 0,
        audioToSpeak = "花园里开满了色彩鲜艳的郁金香",
        options = listOf(
            "Di kebun bermekaran tulip berwarna cerah.",
            "Pekan olahraga seru ini membuat semua tertawa terus.",
            "Tambahkan pot tanaman hijau agar kamar tidak terlihat monoton.",
            "Tema film ini sangat segar dan dekat dengan kenyataan."
        )
    ),

    Exercise(
        id = "u211_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Adik memiliki minat sangat kuat terhadap astronomi.",
        targetHanzi = "弟弟 对 天文学 抱有 非常 浓厚 的 兴趣",
        targetPinyin = "Dìdi duì tiānwénxué bàoyǒu fēicháng nónghòu de xìngqù",
        wordChips = listOf("抱有:bàoyǒu", "浓厚:nónghòu", "天文学:tiānwénxué", "的:de", "对:duì", "兴趣:xìngqù", "非常:fēicháng", "弟弟:Dìdi"),
        correctAnswer = "弟弟,对,天文学,抱有,非常,浓厚,的,兴趣",
        illustrationRes = 0,
        audioToSpeak = "弟弟对天文学抱有非常浓厚的兴趣"
    ),

    Exercise(
        id = "u211_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di kebun bermekaran tulip berwarna cerah.",
        targetHanzi = "花园 里 开 满 了 色彩 鲜艳 的 郁金香",
        targetPinyin = "Huāyuán lǐ kāi mǎn le sècǎi xiānyàn de yùjīnxiāng",
        wordChips = listOf("里:lǐ", "开:kāi", "鲜艳:xiānyàn", "色彩:sècǎi", "郁金香:yùjīnxiāng", "花园:Huāyuán", "满:mǎn", "的:de", "了:le"),
        correctAnswer = "花园,里,开,满,了,色彩,鲜艳,的,郁金香",
        audioToSpeak = "花园里开满了色彩鲜艳的郁金香"
    )
)

val bab211Stage3Part2Exercises = listOf(
    Exercise(
        id = "u211_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "鲜艳",
        targetPinyin = "xiānyàn",
        targetTranslation = "cerah / mencolok warnanya",
        correctAnswer = "cerah / mencolok warnanya",
        audioToSpeak = "鲜艳",
        pictureOptions = listOf(
            PictureOption("u211_s3_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u211_s3_p2_opt1_1", "cerah / mencolok warnanya", "", R.drawable.art_hobby_painting, true),
            PictureOption("u211_s3_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u211_s3_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u211_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "鲜明",
        targetPinyin = "xiānmíng",
        targetTranslation = "jelas / kontras / tegas",
        correctAnswer = "jelas / kontras / tegas",
        audioToSpeak = "鲜明",
        pictureOptions = listOf(
            PictureOption("u211_s3_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u211_s3_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u211_s3_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u211_s3_p2_opt2_1", "jelas / kontras / tegas", "", R.drawable.art_sun_morning, true)
        )
    ),

    Exercise(
        id = "u211_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "浓厚",
        targetPinyin = "nónghòu",
        targetTranslation = "kental",
        correctAnswer = "kental",
        audioToSpeak = "浓厚",
        pictureOptions = listOf(
            PictureOption("u211_s3_p2_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u211_s3_p2_q3_pc1_opt2", "kental", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u211_s3_p2_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u211_s3_p2_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u211_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u211_s3_p2_m3_1", "浓厚", "nónghòu", "kental"),
            MatchPairItem("u211_s3_p2_m3_2", "鲜艳", "xiānyàn", "cerah / mencolok warnanya"),
            MatchPairItem("u211_s3_p2_m3_3", "鲜明", "xiānmíng", "jelas / kontras / tegas")
        )
    ),

    Exercise(
        id = "u211_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cerah / mencolok warnanya",
        sentenceWithBlank = "鲜艳 (________)",
        targetHanzi = "鲜艳",
        targetPinyin = "xiānyàn",
        correctAnswer = "xianyan",
        keyboardKeys = listOf("x", "i", "a", "n", "y", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "鲜艳"
    ),

    Exercise(
        id = "u211_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jelas / kontras / tegas",
        sentenceWithBlank = "鲜明 (________)",
        targetHanzi = "鲜明",
        targetPinyin = "xiānmíng",
        correctAnswer = "xianming",
        keyboardKeys = listOf("x", "i", "a", "n", "m", "g", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "鲜明"
    ),

    Exercise(
        id = "u211_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 两 张 照片 形成 了 鲜明 的 对比",
        targetPinyin = "Zhè liǎng zhāng zhàopiàn xíngchéng le xiānmíng de duìbǐ",
        targetTranslation = "Kedua foto ini membentuk kontras yang sangat jelas.",
        correctAnswer = "Kedua foto ini membentuk kontras yang sangat jelas.",
        audioToSpeak = "这两张照片形成了鲜明的对比",
        options = listOf(
            "Kedua foto ini membentuk kontras yang sangat jelas.",
            "Adik memiliki minat sangat kuat terhadap astronomi.",
            "Di kebun bermekaran tulip berwarna cerah.",
            "Suasana hari raya di jalan tua sangat kental."
        )
    ),

    Exercise(
        id = "u211_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "老街 上 节日 的 气氛 十分 浓厚",
        targetPinyin = "Lǎojiē shàng jiérì de qìfēn shífēn nónghòu",
        targetTranslation = "Suasana hari raya di jalan tua sangat kental.",
        correctAnswer = "Suasana hari raya di jalan tua sangat kental.",
        illustrationRes = 0,
        audioToSpeak = "老街上节日的气氛十分浓厚",
        options = listOf(
            "Suasana hari raya di jalan tua sangat kental.",
            "Tambahkan pot tanaman hijau agar kamar tidak terlihat monoton.",
            "Tema film ini sangat segar dan dekat dengan kenyataan.",
            "Cara guru mengajar penuh keseruan, semua murid suka menyimak."
        )
    ),

    Exercise(
        id = "u211_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kedua foto ini membentuk kontras yang sangat jelas.",
        targetHanzi = "这 两 张 照片 形成 了 鲜明 的 对比",
        targetPinyin = "Zhè liǎng zhāng zhàopiàn xíngchéng le xiānmíng de duìbǐ",
        wordChips = listOf("了:le", "张:zhāng", "的:de", "对比:duìbǐ", "两:liǎng", "鲜明:xiānmíng", "照片:zhàopiàn", "这:Zhè", "形成:xíngchéng"),
        correctAnswer = "这,两,张,照片,形成,了,鲜明,的,对比",
        illustrationRes = 0,
        audioToSpeak = "这两张照片形成了鲜明的对比"
    ),

    Exercise(
        id = "u211_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Suasana hari raya di jalan tua sangat kental.",
        targetHanzi = "老街 上 节日 的 气氛 十分 浓厚",
        targetPinyin = "Lǎojiē shàng jiérì de qìfēn shífēn nónghòu",
        wordChips = listOf("上:shàng", "的:de", "气氛:qìfēn", "节日:jiérì", "老街:Lǎojiē", "十分:shífēn", "浓厚:nónghòu"),
        correctAnswer = "老街,上,节日,的,气氛,十分,浓厚",
        audioToSpeak = "老街上节日的气氛十分浓厚"
    )
)
