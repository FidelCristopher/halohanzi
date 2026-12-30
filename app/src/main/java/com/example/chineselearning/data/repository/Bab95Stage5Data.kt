package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab95Stage5Part1Exercises = listOf(
    Exercise(
        id = "u95_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们要注意卫生。",
        targetPinyin = "Wǒmen yào zhùyì wèishēng.",
        targetTranslation = "Kita harus memperhatikan kebersihan.",
        dialogueSpeakerText = "弟弟躺在床上。",
        dialogueSpeakerPinyin = "Dìdi tǎng zài chuángshang.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("卫生。:wèishēng.", "我们:Wǒmen", "要:yào", "注意:zhùyì"),
        correctAnswer = "我们,要,注意,卫生。",
        audioToSpeak = "我们要注意卫生。"
    ),
    Exercise(
        id = "u95_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "弟弟躺在床上。",
        targetPinyin = "Dìdi tǎng zài chuángshang.",
        targetTranslation = "Adik laki-laki berbaring di atas tempat tidur.",
        dialogueSpeakerText = "我们要注意卫生。",
        dialogueSpeakerPinyin = "Wǒmen yào zhùyì wèishēng.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("床上。:chuángshang.", "在:zài", "弟弟:Dìdi", "躺:tǎng"),
        correctAnswer = "弟弟,躺,在,床上。",
        audioToSpeak = "弟弟躺在床上。"
    ),
    Exercise(
        id = "u95_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们要注意卫生。",
        targetPinyin = "Wǒmen yào zhùyì wèishēng.",
        targetTranslation = "Kita harus memperhatikan kebersihan.",
        sentenceWithBlank = "____ 要 注意 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "卫生。:wèishēng.", "要:yào", "注意:zhùyì"),
        correctAnswer = "我们,卫生。",
        audioToSpeak = "我们要注意卫生。"
    ),
    Exercise(
        id = "u95_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "弟弟躺在床上。",
        targetPinyin = "Dìdi tǎng zài chuángshang.",
        targetTranslation = "Adik laki-laki berbaring di atas tempat tidur.",
        sentenceWithBlank = "____ 躺 在 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("弟弟:Dìdi", "床上。:chuángshang.", "在:zài", "躺:tǎng"),
        correctAnswer = "弟弟,床上。",
        audioToSpeak = "弟弟躺在床上。"
    ),
    Exercise(
        id = "u95_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "卫生",
        targetPinyin = "wèishēng",
        targetTranslation = "Kebersihan / sanitasi",
        correctAnswer = "Kebersihan / sanitasi",
        audioToSpeak = "卫生",
        pictureOptions = listOf(
            PictureOption("u95_s5_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u95_s5_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u95_s5_p1_opt1_1", "Kebersihan / sanitasi", "", R.drawable.art_clean_bath, true),
            PictureOption("u95_s5_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u95_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "躺",
        targetPinyin = "tǎng",
        targetTranslation = "Berbaring",
        correctAnswer = "Berbaring",
        audioToSpeak = "躺",
        pictureOptions = listOf(
            PictureOption("u95_s5_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u95_s5_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u95_s5_p1_opt2_1", "Berbaring", "", R.drawable.art_calendar_clock, true),
            PictureOption("u95_s5_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u95_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "千万",
        targetPinyin = "qiānwàn",
        targetTranslation = "Jangan sekali-kali",
        correctAnswer = "Jangan sekali-kali",
        audioToSpeak = "千万",
        pictureOptions = listOf(
            PictureOption("u95_s5_p1_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u95_s5_p1_q3_pc1_opt4", "Jangan sekali-kali", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u95_s5_p1_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u95_s5_p1_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u95_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u95_s5_p1_m3_1", "卫生", "wèishēng", "Kebersihan / sanitasi"),
            MatchPairItem("u95_s5_p1_m3_2", "躺", "tǎng", "Berbaring"),
            MatchPairItem("u95_s5_p1_m3_3", "千万", "qiānwàn", "Jangan sekali-kali")
        )
    ),

    Exercise(
        id = "u95_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kebersihan / sanitasi",
        sentenceWithBlank = "卫生 (________)",
        targetHanzi = "卫生",
        targetPinyin = "wèishēng",
        correctAnswer = "weisheng",
        keyboardKeys = listOf("w", "e", "i", "s", "h", "n", "g", "a", "o", "u", "t", "l"),
        audioToSpeak = "卫生"
    ),

    Exercise(
        id = "u95_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berbaring",
        sentenceWithBlank = "躺 (________)",
        targetHanzi = "躺",
        targetPinyin = "tǎng",
        correctAnswer = "tang",
        keyboardKeys = listOf("t", "a", "n", "g", "e", "i", "o", "u", "h", "s", "l", "m"),
        audioToSpeak = "躺"
    ),

    Exercise(
        id = "u95_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 要 注意 卫生。",
        targetPinyin = "Wǒmen yào zhùyì wèishēng.",
        targetTranslation = "Kita harus memperhatikan kebersihan.",
        correctAnswer = "Kita harus memperhatikan kebersihan.",
        audioToSpeak = "我们要注意卫生。",
        options = listOf(
            "Kita harus memperhatikan kebersihan.",
            "Daun teh jenis ini sangat harum.",
            "Di kebun binatang ada harimau.",
            "Beruang ini sangat lucu."
        )
    ),

    Exercise(
        id = "u95_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "弟弟 躺 在 床上。",
        targetPinyin = "Dìdi tǎng zài chuángshang.",
        targetTranslation = "Adik laki-laki berbaring di atas tempat tidur.",
        correctAnswer = "Adik laki-laki berbaring di atas tempat tidur.",
        illustrationRes = 0,
        audioToSpeak = "弟弟躺在床上。",
        options = listOf(
            "Adik laki-laki berbaring di atas tempat tidur.",
            "Jangan sekali-kali lupa membawa ponsel!",
            "Rumah makan ini sangat bersih dan higienis.",
            "Usia mereka berdua sama."
        )
    ),

    Exercise(
        id = "u95_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita harus memperhatikan kebersihan.",
        targetHanzi = "我们 要 注意 卫生。",
        targetPinyin = "Wǒmen yào zhùyì wèishēng.",
        wordChips = listOf("卫生。:wèishēng.", "我们:Wǒmen", "要:yào", "注意:zhùyì"),
        correctAnswer = "我们,要,注意,卫生。",
        illustrationRes = 0,
        audioToSpeak = "我们要注意卫生。"
    ),

    Exercise(
        id = "u95_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Adik laki-laki berbaring di atas tempat tidur.",
        targetHanzi = "弟弟 躺 在 床上。",
        targetPinyin = "Dìdi tǎng zài chuángshang.",
        wordChips = listOf("床上。:chuángshang.", "在:zài", "弟弟:Dìdi", "躺:tǎng"),
        correctAnswer = "弟弟,躺,在,床上。",
        audioToSpeak = "弟弟躺在床上。"
    )
)

val bab95Stage5Part2Exercises = listOf(
    Exercise(
        id = "u95_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "躺",
        targetPinyin = "tǎng",
        targetTranslation = "Berbaring",
        correctAnswer = "Berbaring",
        audioToSpeak = "躺",
        pictureOptions = listOf(
            PictureOption("u95_s5_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u95_s5_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u95_s5_p2_opt1_1", "Berbaring", "", R.drawable.art_rel_couple, true),
            PictureOption("u95_s5_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u95_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "千万",
        targetPinyin = "qiānwàn",
        targetTranslation = "Jangan sekali-kali",
        correctAnswer = "Jangan sekali-kali",
        audioToSpeak = "千万",
        pictureOptions = listOf(
            PictureOption("u95_s5_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u95_s5_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u95_s5_p2_opt2_1", "Jangan sekali-kali", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u95_s5_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u95_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "卫生",
        targetPinyin = "wèishēng",
        targetTranslation = "Kebersihan / sanitasi",
        correctAnswer = "Kebersihan / sanitasi",
        audioToSpeak = "卫生",
        pictureOptions = listOf(
            PictureOption("u95_s5_p2_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u95_s5_p2_q3_pc1_opt1", "Kebersihan / sanitasi", "", R.drawable.art_clean_bath, true),
            PictureOption("u95_s5_p2_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u95_s5_p2_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u95_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u95_s5_p2_m3_1", "卫生", "wèishēng", "Kebersihan / sanitasi"),
            MatchPairItem("u95_s5_p2_m3_2", "躺", "tǎng", "Berbaring"),
            MatchPairItem("u95_s5_p2_m3_3", "千万", "qiānwàn", "Jangan sekali-kali")
        )
    ),

    Exercise(
        id = "u95_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berbaring",
        sentenceWithBlank = "躺 (________)",
        targetHanzi = "躺",
        targetPinyin = "tǎng",
        correctAnswer = "tang",
        keyboardKeys = listOf("t", "a", "n", "g", "e", "i", "o", "u", "h", "s", "l", "m"),
        audioToSpeak = "躺"
    ),

    Exercise(
        id = "u95_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Jangan sekali-kali",
        sentenceWithBlank = "千万 (________)",
        targetHanzi = "千万",
        targetPinyin = "qiānwàn",
        correctAnswer = "qianwan",
        keyboardKeys = listOf("q", "i", "a", "n", "w", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "千万"
    ),

    Exercise(
        id = "u95_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "千万 别 忘记 带 手机！",
        targetPinyin = "Qiānwàn bié wàngjì dài shǒujī!",
        targetTranslation = "Jangan sekali-kali lupa membawa ponsel!",
        correctAnswer = "Jangan sekali-kali lupa membawa ponsel!",
        audioToSpeak = "千万别忘记带手机！",
        options = listOf(
            "Jangan sekali-kali lupa membawa ponsel!",
            "Di kebun binatang ada harimau.",
            "Beruang ini sangat lucu.",
            "Semua hewan membutuhkan makanan yang cukup."
        )
    ),

    Exercise(
        id = "u95_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 家 饭馆 非常 干净 卫生。",
        targetPinyin = "Zhè jiā fànguǎn fēicháng gānjìng wèishēng.",
        targetTranslation = "Rumah makan ini sangat bersih dan higienis.",
        correctAnswer = "Rumah makan ini sangat bersih dan higienis.",
        illustrationRes = 0,
        audioToSpeak = "这家饭馆非常干净卫生。",
        options = listOf(
            "Rumah makan ini sangat bersih dan higienis.",
            "Jangan sekali-kali lupa membawa ponsel!",
            "Usia mereka berdua sama.",
            "Kucing kecil itu sudah melahirkan anak."
        )
    ),

    Exercise(
        id = "u95_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jangan sekali-kali lupa membawa ponsel!",
        targetHanzi = "千万 别 忘记 带 手机！",
        targetPinyin = "Qiānwàn bié wàngjì dài shǒujī!",
        wordChips = listOf("忘记:wàngjì", "千万:Qiānwàn", "别:bié", "手机！:shǒujī!", "带:dài"),
        correctAnswer = "千万,别,忘记,带,手机！",
        illustrationRes = 0,
        audioToSpeak = "千万别忘记带手机！"
    ),

    Exercise(
        id = "u95_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Rumah makan ini sangat bersih dan higienis.",
        targetHanzi = "这 家 饭馆 非常 干净 卫生。",
        targetPinyin = "Zhè jiā fànguǎn fēicháng gānjìng wèishēng.",
        wordChips = listOf("家:jiā", "非常:fēicháng", "干净:gānjìng", "这:Zhè", "卫生。:wèishēng.", "饭馆:fànguǎn"),
        correctAnswer = "这,家,饭馆,非常,干净,卫生。",
        audioToSpeak = "这家饭馆非常干净卫生。"
    )
)
