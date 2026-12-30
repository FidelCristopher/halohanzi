package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab93Stage2Part1Exercises = listOf(
    Exercise(
        id = "u93_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "妈妈喜欢逛商店。",
        targetPinyin = "Māma xǐhuan guàng shāngdiàn.",
        targetTranslation = "Ibu suka jalan-jalan di toko.",
        dialogueSpeakerText = "学校明天举行比赛。",
        dialogueSpeakerPinyin = "Xuéxiào míngtiān jǔxíng bǐsài.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("妈妈:Māma", "逛:guàng", "喜欢:xǐhuan", "商店。:shāngdiàn."),
        correctAnswer = "妈妈,喜欢,逛,商店。",
        audioToSpeak = "妈妈喜欢逛商店。"
    ),
    Exercise(
        id = "u93_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "学校明天举行比赛。",
        targetPinyin = "Xuéxiào míngtiān jǔxíng bǐsài.",
        targetTranslation = "Sekolah besok menyelenggarakan lomba.",
        dialogueSpeakerText = "妈妈喜欢逛商店。",
        dialogueSpeakerPinyin = "Māma xǐhuan guàng shāngdiàn.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("学校:Xuéxiào", "比赛。:bǐsài.", "明天:míngtiān", "举行:jǔxíng"),
        correctAnswer = "学校,明天,举行,比赛。",
        audioToSpeak = "学校明天举行比赛。"
    ),
    Exercise(
        id = "u93_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "妈妈喜欢逛商店。",
        targetPinyin = "Māma xǐhuan guàng shāngdiàn.",
        targetTranslation = "Ibu suka jalan-jalan di toko.",
        sentenceWithBlank = "____ 喜欢 逛 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("妈妈:Māma", "商店。:shāngdiàn.", "逛:guàng", "喜欢:xǐhuan"),
        correctAnswer = "妈妈,商店。",
        audioToSpeak = "妈妈喜欢逛商店。"
    ),
    Exercise(
        id = "u93_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "学校明天举行比赛。",
        targetPinyin = "Xuéxiào míngtiān jǔxíng bǐsài.",
        targetTranslation = "Sekolah besok menyelenggarakan lomba.",
        sentenceWithBlank = "____ 明天 举行 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("学校:Xuéxiào", "比赛。:bǐsài.", "明天:míngtiān", "举行:jǔxíng"),
        correctAnswer = "学校,比赛。",
        audioToSpeak = "学校明天举行比赛。"
    ),
    Exercise(
        id = "u93_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "举行",
        targetPinyin = "jǔxíng",
        targetTranslation = "Menyelenggarakan",
        correctAnswer = "Menyelenggarakan",
        audioToSpeak = "举行",
        pictureOptions = listOf(
            PictureOption("u93_s2_p1_opt1_1", "Menyelenggarakan", "", R.drawable.art_trans_go, true),
            PictureOption("u93_s2_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u93_s2_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u93_s2_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u93_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "逛",
        targetPinyin = "guàng",
        targetTranslation = "Berjalan-jalan / keliling",
        correctAnswer = "Berjalan-jalan / keliling",
        audioToSpeak = "逛",
        pictureOptions = listOf(
            PictureOption("u93_s2_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u93_s2_p1_opt2_1", "Berjalan-jalan / keliling", "", R.drawable.art_cloth_shoes, true),
            PictureOption("u93_s2_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u93_s2_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u93_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "末",
        targetPinyin = "mò",
        targetTranslation = "Akhir / penghujung",
        correctAnswer = "Akhir / penghujung",
        audioToSpeak = "末",
        pictureOptions = listOf(
            PictureOption("u93_s2_p1_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u93_s2_p1_q3_pc1_opt2", "Akhir / penghujung", "", R.drawable.art_cal_today, true),
            PictureOption("u93_s2_p1_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u93_s2_p1_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u93_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u93_s2_p1_m3_1", "举行", "jǔxíng", "Menyelenggarakan"),
            MatchPairItem("u93_s2_p1_m3_2", "逛", "guàng", "Berjalan-jalan / keliling"),
            MatchPairItem("u93_s2_p1_m3_3", "末", "mò", "Akhir / penghujung")
        )
    ),

    Exercise(
        id = "u93_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menyelenggarakan",
        sentenceWithBlank = "举行 (________)",
        targetHanzi = "举行",
        targetPinyin = "jǔxíng",
        correctAnswer = "juxing",
        keyboardKeys = listOf("j", "u", "x", "i", "n", "g", "a", "e", "o", "h", "s", "t"),
        audioToSpeak = "举行"
    ),

    Exercise(
        id = "u93_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berjalan-jalan / keliling",
        sentenceWithBlank = "逛 (________)",
        targetHanzi = "逛",
        targetPinyin = "guàng",
        correctAnswer = "guang",
        keyboardKeys = listOf("g", "u", "a", "n", "e", "i", "o", "h", "s", "t", "l", "m"),
        audioToSpeak = "逛"
    ),

    Exercise(
        id = "u93_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妈妈 喜欢 逛 商店。",
        targetPinyin = "Māma xǐhuan guàng shāngdiàn.",
        targetTranslation = "Ibu suka jalan-jalan di toko.",
        correctAnswer = "Ibu suka jalan-jalan di toko.",
        audioToSpeak = "妈妈喜欢逛商店。",
        options = listOf(
            "Ibu suka jalan-jalan di toko.",
            "Akhir bulan ini kami libur.",
            "Saya dan teman pergi jalan-jalan ke taman.",
            "Kami sering berkomunikasi bersama."
        )
    ),

    Exercise(
        id = "u93_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "学校 明天 举行 比赛。",
        targetPinyin = "Xuéxiào míngtiān jǔxíng bǐsài.",
        targetTranslation = "Sekolah besok menyelenggarakan lomba.",
        correctAnswer = "Sekolah besok menyelenggarakan lomba.",
        illustrationRes = 0,
        audioToSpeak = "学校明天举行比赛。",
        options = listOf(
            "Sekolah besok menyelenggarakan lomba.",
            "Tiongkok memiliki banyak suku bangsa.",
            "Hanya sebagian kecil orang yang tahu hal ini.",
            "Antar suku bangsa yang berbeda bisa lebih banyak berkomunikasi."
        )
    ),

    Exercise(
        id = "u93_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ibu suka jalan-jalan di toko.",
        targetHanzi = "妈妈 喜欢 逛 商店。",
        targetPinyin = "Māma xǐhuan guàng shāngdiàn.",
        wordChips = listOf("妈妈:Māma", "逛:guàng", "喜欢:xǐhuan", "商店。:shāngdiàn."),
        correctAnswer = "妈妈,喜欢,逛,商店。",
        illustrationRes = 0,
        audioToSpeak = "妈妈喜欢逛商店。"
    ),

    Exercise(
        id = "u93_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sekolah besok menyelenggarakan lomba.",
        targetHanzi = "学校 明天 举行 比赛。",
        targetPinyin = "Xuéxiào míngtiān jǔxíng bǐsài.",
        wordChips = listOf("学校:Xuéxiào", "比赛。:bǐsài.", "明天:míngtiān", "举行:jǔxíng"),
        correctAnswer = "学校,明天,举行,比赛。",
        audioToSpeak = "学校明天举行比赛。"
    )
)

val bab93Stage2Part2Exercises = listOf(
    Exercise(
        id = "u93_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "逛",
        targetPinyin = "guàng",
        targetTranslation = "Berjalan-jalan / keliling",
        correctAnswer = "Berjalan-jalan / keliling",
        audioToSpeak = "逛",
        pictureOptions = listOf(
            PictureOption("u93_s2_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u93_s2_p2_opt1_1", "Berjalan-jalan / keliling", "", R.drawable.art_cloth_shoes, true),
            PictureOption("u93_s2_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u93_s2_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u93_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "末",
        targetPinyin = "mò",
        targetTranslation = "Akhir / penghujung",
        correctAnswer = "Akhir / penghujung",
        audioToSpeak = "末",
        pictureOptions = listOf(
            PictureOption("u93_s2_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u93_s2_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u93_s2_p2_opt2_1", "Akhir / penghujung", "", R.drawable.art_cal_today, true),
            PictureOption("u93_s2_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u93_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "举行",
        targetPinyin = "jǔxíng",
        targetTranslation = "Menyelenggarakan",
        correctAnswer = "Menyelenggarakan",
        audioToSpeak = "举行",
        pictureOptions = listOf(
            PictureOption("u93_s2_p2_q3_pc1_opt2", "Menyelenggarakan", "", R.drawable.art_trans_go, true),
            PictureOption("u93_s2_p2_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u93_s2_p2_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u93_s2_p2_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u93_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u93_s2_p2_m3_1", "举行", "jǔxíng", "Menyelenggarakan"),
            MatchPairItem("u93_s2_p2_m3_2", "逛", "guàng", "Berjalan-jalan / keliling"),
            MatchPairItem("u93_s2_p2_m3_3", "末", "mò", "Akhir / penghujung")
        )
    ),

    Exercise(
        id = "u93_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berjalan-jalan / keliling",
        sentenceWithBlank = "逛 (________)",
        targetHanzi = "逛",
        targetPinyin = "guàng",
        correctAnswer = "guang",
        keyboardKeys = listOf("g", "u", "a", "n", "e", "i", "o", "h", "s", "t", "l", "m"),
        audioToSpeak = "逛"
    ),

    Exercise(
        id = "u93_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Akhir / penghujung",
        sentenceWithBlank = "末 (________)",
        targetHanzi = "末",
        targetPinyin = "mò",
        correctAnswer = "mo",
        keyboardKeys = listOf("m", "o", "a", "e", "i", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "末"
    ),

    Exercise(
        id = "u93_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 个 月 末 我们 放假。",
        targetPinyin = "Zhè ge yuè mò wǒmen fàngjià.",
        targetTranslation = "Akhir bulan ini kami libur.",
        correctAnswer = "Akhir bulan ini kami libur.",
        audioToSpeak = "这个月末我们放假。",
        options = listOf(
            "Akhir bulan ini kami libur.",
            "Saya dan teman pergi jalan-jalan ke taman.",
            "Kami sering berkomunikasi bersama.",
            "Tiongkok memiliki banyak suku bangsa."
        )
    ),

    Exercise(
        id = "u93_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 和 朋友 去 逛 公园。",
        targetPinyin = "Wǒ hé péngyou qù guàng gōngyuán.",
        targetTranslation = "Saya dan teman pergi jalan-jalan ke taman.",
        correctAnswer = "Saya dan teman pergi jalan-jalan ke taman.",
        illustrationRes = 0,
        audioToSpeak = "我和朋友去逛公园。",
        options = listOf(
            "Saya dan teman pergi jalan-jalan ke taman.",
            "Hanya sebagian kecil orang yang tahu hal ini.",
            "Antar suku bangsa yang berbeda bisa lebih banyak berkomunikasi.",
            "Air sungai terus mengalir ke depan."
        )
    ),

    Exercise(
        id = "u93_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir bulan ini kami libur.",
        targetHanzi = "这 个 月 末 我们 放假。",
        targetPinyin = "Zhè ge yuè mò wǒmen fàngjià.",
        wordChips = listOf("我们:wǒmen", "月:yuè", "这:Zhè", "放假。:fàngjià.", "个:ge", "末:mò"),
        correctAnswer = "这,个,月,末,我们,放假。",
        illustrationRes = 0,
        audioToSpeak = "这个月末我们放假。"
    ),

    Exercise(
        id = "u93_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya dan teman pergi jalan-jalan ke taman.",
        targetHanzi = "我 和 朋友 去 逛 公园。",
        targetPinyin = "Wǒ hé péngyou qù guàng gōngyuán.",
        wordChips = listOf("朋友:péngyou", "公园。:gōngyuán.", "我:Wǒ", "和:hé", "去:qù", "逛:guàng"),
        correctAnswer = "我,和,朋友,去,逛,公园。",
        audioToSpeak = "我和朋友去逛公园。"
    )
)
