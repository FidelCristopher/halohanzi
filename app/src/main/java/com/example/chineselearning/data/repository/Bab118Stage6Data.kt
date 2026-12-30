package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab118Stage6Part1Exercises = listOf(
    Exercise(
        id = "u118_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "老师强调了安全。",
        targetPinyin = "Lǎoshī qiángdiào le ānquán.",
        targetTranslation = "Guru menekankan keselamatan.",
        dialogueSpeakerText = "很高兴认识你！",
        dialogueSpeakerPinyin = "Hěn gāoxìng rènshi nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("老师:Lǎoshī", "了:le", "强调:qiángdiào", "安全。:ānquán."),
        correctAnswer = "老师,强调,了,安全。",
        audioToSpeak = "老师强调了安全。"
    ),
    Exercise(
        id = "u118_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "大家纷纷表示同意。",
        targetPinyin = "Dàjiā fēnfēn biǎoshì tóngyì.",
        targetTranslation = "Semua orang satu per satu menyatakan setuju.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("大家:Dàjiā", "纷纷:fēnfēn", "表示:biǎoshì", "同意。:tóngyì."),
        correctAnswer = "大家,纷纷,表示,同意。",
        audioToSpeak = "大家纷纷表示同意。"
    ),
    Exercise(
        id = "u118_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "老师强调了安全。",
        targetPinyin = "Lǎoshī qiángdiào le ānquán.",
        targetTranslation = "Guru menekankan keselamatan.",
        sentenceWithBlank = "____ 强调 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("老师:Lǎoshī", "安全。:ānquán.", "了:le", "强调:qiángdiào"),
        correctAnswer = "老师,安全。",
        audioToSpeak = "老师强调了安全。"
    ),
    Exercise(
        id = "u118_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "大家纷纷表示同意。",
        targetPinyin = "Dàjiā fēnfēn biǎoshì tóngyì.",
        targetTranslation = "Semua orang satu per satu menyatakan setuju.",
        sentenceWithBlank = "____ 纷纷 表示 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("大家:Dàjiā", "同意。:tóngyì.", "纷纷:fēnfēn", "表示:biǎoshì"),
        correctAnswer = "大家,同意。",
        audioToSpeak = "大家纷纷表示同意。"
    ),
    Exercise(
        id = "u118_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "强调",
        targetPinyin = "qiángdiào",
        targetTranslation = "Menekankan",
        correctAnswer = "Menekankan",
        audioToSpeak = "强调",
        pictureOptions = listOf(
            PictureOption("u118_s6_p1_opt1_1", "Menekankan", "", R.drawable.art_sport_fitness, true),
            PictureOption("u118_s6_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u118_s6_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u118_s6_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u118_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "意味着",
        targetPinyin = "yìwèizhe",
        targetTranslation = "Berarti / menandakan",
        correctAnswer = "Berarti / menandakan",
        audioToSpeak = "意味着",
        pictureOptions = listOf(
            PictureOption("u118_s6_p1_opt2_1", "Berarti / menandakan", "", R.drawable.art_food_restaurant, true),
            PictureOption("u118_s6_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u118_s6_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u118_s6_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u118_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "纷纷",
        targetPinyin = "fēnfēn",
        targetTranslation = "Satu per satu",
        correctAnswer = "Satu per satu",
        audioToSpeak = "纷纷",
        pictureOptions = listOf(
            PictureOption("u118_s6_p1_q3_pc1_opt4", "Satu per satu", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u118_s6_p1_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u118_s6_p1_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u118_s6_p1_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u118_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u118_s6_p1_m3_1", "强调", "qiángdiào", "Menekankan"),
            MatchPairItem("u118_s6_p1_m3_2", "意味着", "yìwèizhe", "Berarti / menandakan"),
            MatchPairItem("u118_s6_p1_m3_3", "纷纷", "fēnfēn", "Satu per satu")
        )
    ),

    Exercise(
        id = "u118_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menekankan",
        sentenceWithBlank = "强调 (________)",
        targetHanzi = "强调",
        targetPinyin = "qiángdiào",
        correctAnswer = "qiangdiao",
        keyboardKeys = listOf("q", "i", "a", "n", "g", "d", "o", "e", "u", "h", "s", "t"),
        audioToSpeak = "强调"
    ),

    Exercise(
        id = "u118_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berarti / menandakan",
        sentenceWithBlank = "意味着 (________)",
        targetHanzi = "意味着",
        targetPinyin = "yìwèizhe",
        correctAnswer = "yiweizhe",
        keyboardKeys = listOf("y", "i", "w", "e", "z", "h", "a", "o", "u", "n", "g", "s"),
        audioToSpeak = "意味着"
    ),

    Exercise(
        id = "u118_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老师 强调 了 安全。",
        targetPinyin = "Lǎoshī qiángdiào le ānquán.",
        targetTranslation = "Guru menekankan keselamatan.",
        correctAnswer = "Guru menekankan keselamatan.",
        audioToSpeak = "老师强调了安全。",
        options = listOf(
            "Guru menekankan keselamatan.",
            "Penggaris ini panjangnya dua puluh sentimeter.",
            "Usianya kira-kira sekitar tiga puluh tahun.",
            "Berlari setiap hari dapat menjaga bentuk tubuh yang baik."
        )
    ),

    Exercise(
        id = "u118_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "大家 纷纷 表示 同意。",
        targetPinyin = "Dàjiā fēnfēn biǎoshì tóngyì.",
        targetTranslation = "Semua orang satu per satu menyatakan setuju.",
        correctAnswer = "Semua orang satu per satu menyatakan setuju.",
        illustrationRes = 0,
        audioToSpeak = "大家纷纷表示同意。",
        options = listOf(
            "Semua orang satu per satu menyatakan setuju.",
            "Guru menekankan keselamatan.",
            "Turun hujan berarti cuaca akan menjadi dingin.",
            "Guru sekali lagi menekankan agar mengulang pelajaran setiap hari."
        )
    ),

    Exercise(
        id = "u118_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Guru menekankan keselamatan.",
        targetHanzi = "老师 强调 了 安全。",
        targetPinyin = "Lǎoshī qiángdiào le ānquán.",
        wordChips = listOf("老师:Lǎoshī", "了:le", "强调:qiángdiào", "安全。:ānquán."),
        correctAnswer = "老师,强调,了,安全。",
        illustrationRes = 0,
        audioToSpeak = "老师强调了安全。"
    ),

    Exercise(
        id = "u118_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua orang satu per satu menyatakan setuju.",
        targetHanzi = "大家 纷纷 表示 同意。",
        targetPinyin = "Dàjiā fēnfēn biǎoshì tóngyì.",
        wordChips = listOf("大家:Dàjiā", "纷纷:fēnfēn", "表示:biǎoshì", "同意。:tóngyì."),
        correctAnswer = "大家,纷纷,表示,同意。",
        audioToSpeak = "大家纷纷表示同意。"
    )
)

val bab118Stage6Part2Exercises = listOf(
    Exercise(
        id = "u118_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "意味着",
        targetPinyin = "yìwèizhe",
        targetTranslation = "Berarti / menandakan",
        correctAnswer = "Berarti / menandakan",
        audioToSpeak = "意味着",
        pictureOptions = listOf(
            PictureOption("u118_s6_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u118_s6_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u118_s6_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u118_s6_p2_opt1_1", "Berarti / menandakan", "", R.drawable.art_food_restaurant, true)
        )
    ),

    Exercise(
        id = "u118_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "纷纷",
        targetPinyin = "fēnfēn",
        targetTranslation = "Satu per satu",
        correctAnswer = "Satu per satu",
        audioToSpeak = "纷纷",
        pictureOptions = listOf(
            PictureOption("u118_s6_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u118_s6_p2_opt2_1", "Satu per satu", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u118_s6_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u118_s6_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u118_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "强调",
        targetPinyin = "qiángdiào",
        targetTranslation = "Menekankan",
        correctAnswer = "Menekankan",
        audioToSpeak = "强调",
        pictureOptions = listOf(
            PictureOption("u118_s6_p2_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u118_s6_p2_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u118_s6_p2_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u118_s6_p2_q3_pc1_opt4", "Menekankan", "", R.drawable.art_sport_fitness, true)
        )
    ),
    Exercise(
        id = "u118_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u118_s6_p2_m3_1", "强调", "qiángdiào", "Menekankan"),
            MatchPairItem("u118_s6_p2_m3_2", "意味着", "yìwèizhe", "Berarti / menandakan"),
            MatchPairItem("u118_s6_p2_m3_3", "纷纷", "fēnfēn", "Satu per satu")
        )
    ),

    Exercise(
        id = "u118_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berarti / menandakan",
        sentenceWithBlank = "意味着 (________)",
        targetHanzi = "意味着",
        targetPinyin = "yìwèizhe",
        correctAnswer = "yiweizhe",
        keyboardKeys = listOf("y", "i", "w", "e", "z", "h", "a", "o", "u", "n", "g", "s"),
        audioToSpeak = "意味着"
    ),

    Exercise(
        id = "u118_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Satu per satu",
        sentenceWithBlank = "纷纷 (________)",
        targetHanzi = "纷纷",
        targetPinyin = "fēnfēn",
        correctAnswer = "fenfen",
        keyboardKeys = listOf("f", "e", "n", "a", "i", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "纷纷"
    ),

    Exercise(
        id = "u118_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "下雨 意味着 天气 要 变 冷了。",
        targetPinyin = "Xiàyǔ yìwèizhe tiānqì yào biàn lěngle.",
        targetTranslation = "Turun hujan berarti cuaca akan menjadi dingin.",
        correctAnswer = "Turun hujan berarti cuaca akan menjadi dingin.",
        audioToSpeak = "下雨意味着天气要变冷了。",
        options = listOf(
            "Turun hujan berarti cuaca akan menjadi dingin.",
            "Usianya kira-kira sekitar tiga puluh tahun.",
            "Berlari setiap hari dapat menjaga bentuk tubuh yang baik.",
            "Ayah akhir-akhir ini sangat sibuk."
        )
    ),

    Exercise(
        id = "u118_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "老师 再次 强调 每天 要 复习。",
        targetPinyin = "Lǎoshī zàicì qiángdiào měitiān yào fùxí.",
        targetTranslation = "Guru sekali lagi menekankan agar mengulang pelajaran setiap hari.",
        correctAnswer = "Guru sekali lagi menekankan agar mengulang pelajaran setiap hari.",
        illustrationRes = 0,
        audioToSpeak = "老师再次强调每天要复习。",
        options = listOf(
            "Guru sekali lagi menekankan agar mengulang pelajaran setiap hari.",
            "Semua orang satu per satu menyatakan setuju.",
            "Turun hujan berarti cuaca akan menjadi dingin.",
            "Dia telah memberikan kontribusi yang sangat besar."
        )
    ),

    Exercise(
        id = "u118_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Turun hujan berarti cuaca akan menjadi dingin.",
        targetHanzi = "下雨 意味着 天气 要 变 冷了。",
        targetPinyin = "Xiàyǔ yìwèizhe tiānqì yào biàn lěngle.",
        wordChips = listOf("天气:tiānqì", "变:biàn", "意味着:yìwèizhe", "要:yào", "下雨:Xiàyǔ", "冷了。:lěngle."),
        correctAnswer = "下雨,意味着,天气,要,变,冷了。",
        illustrationRes = 0,
        audioToSpeak = "下雨意味着天气要变冷了。"
    ),

    Exercise(
        id = "u118_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Guru sekali lagi menekankan agar mengulang pelajaran setiap hari.",
        targetHanzi = "老师 再次 强调 每天 要 复习。",
        targetPinyin = "Lǎoshī zàicì qiángdiào měitiān yào fùxí.",
        wordChips = listOf("再次:zàicì", "强调:qiángdiào", "老师:Lǎoshī", "要:yào", "每天:měitiān", "复习。:fùxí."),
        correctAnswer = "老师,再次,强调,每天,要,复习。",
        audioToSpeak = "老师再次强调每天要复习。"
    )
)
