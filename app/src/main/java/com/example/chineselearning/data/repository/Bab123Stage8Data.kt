package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab123Stage8Part1Exercises = listOf(
    Exercise(
        id = "u123_s8_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她今天发挥很好。",
        targetPinyin = "Tā jīntiān fāhuī hěn hǎo.",
        targetTranslation = "Penampilannya hari ini sangat baik.",
        dialogueSpeakerText = "我明年想去欧洲。",
        dialogueSpeakerPinyin = "Wǒ míngnián xiǎng qù Ōuzhōu.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很:hěn", "她:Tā", "发挥:fāhuī", "好。:hǎo.", "今天:jīntiān"),
        correctAnswer = "她,今天,发挥,很,好。",
        audioToSpeak = "她今天发挥很好。"
    ),
    Exercise(
        id = "u123_s8_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我明年想去欧洲。",
        targetPinyin = "Wǒ míngnián xiǎng qù Ōuzhōu.",
        targetTranslation = "Tahun depan saya ingin pergi ke Eropa.",
        dialogueSpeakerText = "她今天发挥很好。",
        dialogueSpeakerPinyin = "Tā jīntiān fāhuī hěn hǎo.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我:Wǒ", "欧洲。:Ōuzhōu.", "想:xiǎng", "明年:míngnián", "去:qù"),
        correctAnswer = "我,明年,想,去,欧洲。",
        audioToSpeak = "我明年想去欧洲。"
    ),
    Exercise(
        id = "u123_s8_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她今天发挥很好。",
        targetPinyin = "Tā jīntiān fāhuī hěn hǎo.",
        targetTranslation = "Penampilannya hari ini sangat baik.",
        sentenceWithBlank = "____ 今天 发挥 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "好。:hǎo.", "很:hěn", "发挥:fāhuī"),
        correctAnswer = "她,好。",
        audioToSpeak = "她今天发挥很好。"
    ),
    Exercise(
        id = "u123_s8_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我明年想去欧洲。",
        targetPinyin = "Wǒ míngnián xiǎng qù Ōuzhōu.",
        targetTranslation = "Tahun depan saya ingin pergi ke Eropa.",
        sentenceWithBlank = "____ 明年 想 去 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "欧洲。:Ōuzhōu.", "想:xiǎng", "明年:míngnián"),
        correctAnswer = "我,欧洲。",
        audioToSpeak = "我明年想去欧洲。"
    ),
    Exercise(
        id = "u123_s8_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "发挥",
        targetPinyin = "fāhuī",
        targetTranslation = "Mengeluarkan potensi",
        correctAnswer = "Mengeluarkan potensi",
        audioToSpeak = "发挥",
        pictureOptions = listOf(
            PictureOption("u123_s8_p1_opt1_1", "Mengeluarkan potensi", "", R.drawable.art_body_hair, true),
            PictureOption("u123_s8_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u123_s8_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u123_s8_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u123_s8_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "欧洲",
        targetPinyin = "Ōuzhōu",
        targetTranslation = "Eropa",
        correctAnswer = "Eropa",
        audioToSpeak = "欧洲",
        pictureOptions = listOf(
            PictureOption("u123_s8_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u123_s8_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u123_s8_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u123_s8_p1_opt2_1", "Eropa", "", R.drawable.art_tour_travel, true)
        )
    ),

    Exercise(
        id = "u123_s8_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u123_s8_p1_m3_1", "发挥", "fāhuī", "Mengeluarkan potensi"),
            MatchPairItem("u123_s8_p1_m3_2", "欧洲", "Ōuzhōu", "Eropa")
        )
    ),

    Exercise(
        id = "u123_s8_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengeluarkan potensi",
        sentenceWithBlank = "发挥 (________)",
        targetHanzi = "发挥",
        targetPinyin = "fāhuī",
        correctAnswer = "fahui",
        keyboardKeys = listOf("f", "a", "h", "u", "i", "e", "o", "n", "g", "s", "t", "l"),
        audioToSpeak = "发挥"
    ),

    Exercise(
        id = "u123_s8_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Eropa",
        sentenceWithBlank = "欧洲 (________)",
        targetHanzi = "欧洲",
        targetPinyin = "Ōuzhōu",
        correctAnswer = "ouzhou",
        keyboardKeys = listOf("o", "u", "z", "h", "a", "e", "i", "n", "g", "s", "t", "l"),
        audioToSpeak = "欧洲"
    ),

    Exercise(
        id = "u123_s8_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 今天 发挥 很 好。",
        targetPinyin = "Tā jīntiān fāhuī hěn hǎo.",
        targetTranslation = "Penampilannya hari ini sangat baik.",
        correctAnswer = "Penampilannya hari ini sangat baik.",
        audioToSpeak = "她今天发挥很好。",
        options = listOf(
            "Penampilannya hari ini sangat baik.",
            "Dia selalu positif dan bersemangat maju.",
            "Tingkat bahasa Mandarin saya sedang meningkat secara bertahap.",
            "Saya mendengar suara langkah kaki ayah di luar pintu."
        )
    ),

    Exercise(
        id = "u123_s8_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 明年 想 去 欧洲。",
        targetPinyin = "Wǒ míngnián xiǎng qù Ōuzhōu.",
        targetTranslation = "Tahun depan saya ingin pergi ke Eropa.",
        correctAnswer = "Tahun depan saya ingin pergi ke Eropa.",
        illustrationRes = 0,
        audioToSpeak = "我明年想去欧洲。",
        options = listOf(
            "Tahun depan saya ingin pergi ke Eropa.",
            "Mendengar kabar ini semua orang terdiam.",
            "Di dalam sayuran ini terkandung banyak air.",
            "Penampilannya hari ini sangat baik."
        )
    ),

    Exercise(
        id = "u123_s8_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Penampilannya hari ini sangat baik.",
        targetHanzi = "她 今天 发挥 很 好。",
        targetPinyin = "Tā jīntiān fāhuī hěn hǎo.",
        wordChips = listOf("很:hěn", "她:Tā", "发挥:fāhuī", "好。:hǎo.", "今天:jīntiān"),
        correctAnswer = "她,今天,发挥,很,好。",
        illustrationRes = 0,
        audioToSpeak = "她今天发挥很好。"
    ),

    Exercise(
        id = "u123_s8_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tahun depan saya ingin pergi ke Eropa.",
        targetHanzi = "我 明年 想 去 欧洲。",
        targetPinyin = "Wǒ míngnián xiǎng qù Ōuzhōu.",
        wordChips = listOf("我:Wǒ", "欧洲。:Ōuzhōu.", "想:xiǎng", "明年:míngnián", "去:qù"),
        correctAnswer = "我,明年,想,去,欧洲。",
        audioToSpeak = "我明年想去欧洲。"
    )
)

val bab123Stage8Part2Exercises = listOf(
    Exercise(
        id = "u123_s8_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "欧洲",
        targetPinyin = "Ōuzhōu",
        targetTranslation = "Eropa",
        correctAnswer = "Eropa",
        audioToSpeak = "欧洲",
        pictureOptions = listOf(
            PictureOption("u123_s8_p2_opt1_1", "Eropa", "", R.drawable.art_tour_travel, true),
            PictureOption("u123_s8_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u123_s8_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u123_s8_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u123_s8_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "发挥",
        targetPinyin = "fāhuī",
        targetTranslation = "Mengeluarkan potensi",
        correctAnswer = "Mengeluarkan potensi",
        audioToSpeak = "发挥",
        pictureOptions = listOf(
            PictureOption("u123_s8_p2_q2_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u123_s8_p2_q2_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u123_s8_p2_q2_pc1_opt3", "Mengeluarkan potensi", "", R.drawable.art_body_hair, true),
            PictureOption("u123_s8_p2_q2_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u123_s8_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u123_s8_p2_m2_1", "发挥", "fāhuī", "Mengeluarkan potensi"),
            MatchPairItem("u123_s8_p2_m2_2", "欧洲", "Ōuzhōu", "Eropa")
        )
    ),

    Exercise(
        id = "u123_s8_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Eropa",
        sentenceWithBlank = "欧洲 (________)",
        targetHanzi = "欧洲",
        targetPinyin = "Ōuzhōu",
        correctAnswer = "ouzhou",
        keyboardKeys = listOf("o", "u", "z", "h", "a", "e", "i", "n", "g", "s", "t", "l"),
        audioToSpeak = "欧洲"
    ),

    Exercise(
        id = "u123_s8_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "朋友 上个月 去 欧洲 旅游 了。",
        targetPinyin = "Péngyou shànggèyuè qù Ōuzhōu lǚyóu le.",
        targetTranslation = "Bulan lalu teman pergi berwisata ke Eropa.",
        correctAnswer = "Bulan lalu teman pergi berwisata ke Eropa.",
        audioToSpeak = "朋友上个月去欧洲旅游了。",
        options = listOf(
            "Bulan lalu teman pergi berwisata ke Eropa.",
            "Tingkat bahasa Mandarin saya sedang meningkat secara bertahap.",
            "Saya mendengar suara langkah kaki ayah di luar pintu.",
            "Silakan ikuti saya masuk."
        )
    ),

    Exercise(
        id = "u123_s8_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "希望 你 在 比赛中 发挥 水平。",
        targetPinyin = "Xīwàng nǐ zài bǐsàizhōng fāhuī shuǐpíng.",
        targetTranslation = "Semoga kamu bisa mengeluarkan kemampuanmu dalam pertandingan.",
        correctAnswer = "Semoga kamu bisa mengeluarkan kemampuanmu dalam pertandingan.",
        illustrationRes = 0,
        audioToSpeak = "希望你在比赛中发挥水平。",
        options = listOf(
            "Semoga kamu bisa mengeluarkan kemampuanmu dalam pertandingan.",
            "Di dalam sayuran ini terkandung banyak air.",
            "Penampilannya hari ini sangat baik.",
            "Tahun depan saya ingin pergi ke Eropa."
        )
    ),

    Exercise(
        id = "u123_s8_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bulan lalu teman pergi berwisata ke Eropa.",
        targetHanzi = "朋友 上个月 去 欧洲 旅游 了。",
        targetPinyin = "Péngyou shànggèyuè qù Ōuzhōu lǚyóu le.",
        wordChips = listOf("去:qù", "上个月:shànggèyuè", "欧洲:Ōuzhōu", "了。:le.", "朋友:Péngyou", "旅游:lǚyóu"),
        correctAnswer = "朋友,上个月,去,欧洲,旅游,了。",
        illustrationRes = 0,
        audioToSpeak = "朋友上个月去欧洲旅游了。"
    ),

    Exercise(
        id = "u123_s8_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semoga kamu bisa mengeluarkan kemampuanmu dalam pertandingan.",
        targetHanzi = "希望 你 在 比赛中 发挥 水平。",
        targetPinyin = "Xīwàng nǐ zài bǐsàizhōng fāhuī shuǐpíng.",
        wordChips = listOf("在:zài", "比赛中:bǐsàizhōng", "水平。:shuǐpíng.", "你:nǐ", "希望:Xīwàng", "发挥:fāhuī"),
        correctAnswer = "希望,你,在,比赛中,发挥,水平。",
        audioToSpeak = "希望你在比赛中发挥水平。"
    )
)
