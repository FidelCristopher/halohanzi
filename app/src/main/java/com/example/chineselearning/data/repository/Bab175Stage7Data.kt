package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab175Stage7Part1Exercises = listOf(
    Exercise(
        id = "u175_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天天气格外好。",
        targetPinyin = "Jīntiān tiānqì géwài hǎo.",
        targetTranslation = "Cuaca hari ini luar biasa bagus.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("好。:hǎo.", "今天:Jīntiān", "格外:géwài", "天气:tiānqì"),
        correctAnswer = "今天,天气,格外,好。",
        audioToSpeak = "今天天气格外好。"
    ),
    Exercise(
        id = "u175_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我很爱外婆。",
        targetPinyin = "Wǒ hěn ài wàipó.",
        targetTranslation = "Saya sangat menyayangi nenek.",
        dialogueSpeakerText = "你平时喜欢什么？",
        dialogueSpeakerPinyin = "Nǐ píngshí xǐhuan shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很:hěn", "我:Wǒ", "爱:ài", "外婆。:wàipó."),
        correctAnswer = "我,很,爱,外婆。",
        audioToSpeak = "我很爱外婆。"
    ),
    Exercise(
        id = "u175_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天天气格外好。",
        targetPinyin = "Jīntiān tiānqì géwài hǎo.",
        targetTranslation = "Cuaca hari ini luar biasa bagus.",
        sentenceWithBlank = "____ 天气 格外 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "好。:hǎo.", "格外:géwài", "天气:tiānqì"),
        correctAnswer = "今天,好。",
        audioToSpeak = "今天天气格外好。"
    ),
    Exercise(
        id = "u175_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我很爱外婆。",
        targetPinyin = "Wǒ hěn ài wàipó.",
        targetTranslation = "Saya sangat menyayangi nenek.",
        sentenceWithBlank = "____ 很 爱 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "外婆。:wàipó.", "很:hěn", "爱:ài"),
        correctAnswer = "我,外婆。",
        audioToSpeak = "我很爱外婆。"
    ),
    Exercise(
        id = "u175_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外公",
        targetPinyin = "wàigōng",
        targetTranslation = "Kakek (dari ibu)",
        correctAnswer = "Kakek (dari ibu)",
        audioToSpeak = "外公",
        pictureOptions = listOf(
            PictureOption("u175_s7_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u175_s7_p1_opt1_1", "Kakek (dari ibu)", "", R.drawable.art_fam_grandfather, true),
            PictureOption("u175_s7_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u175_s7_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u175_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外婆",
        targetPinyin = "wàipó",
        targetTranslation = "Nenek (dari ibu)",
        correctAnswer = "Nenek (dari ibu)",
        audioToSpeak = "外婆",
        pictureOptions = listOf(
            PictureOption("u175_s7_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u175_s7_p1_opt2_1", "Nenek (dari ibu)", "", R.drawable.art_fam_grandmother, true),
            PictureOption("u175_s7_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u175_s7_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u175_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "格外",
        targetPinyin = "géwài",
        targetTranslation = "Sangat / luar biasa",
        correctAnswer = "Sangat / luar biasa",
        audioToSpeak = "格外",
        pictureOptions = listOf(
            PictureOption("u175_s7_p1_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u175_s7_p1_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u175_s7_p1_q3_pc1_opt1", "Sangat / luar biasa", "", R.drawable.art_pos_out, true),
            PictureOption("u175_s7_p1_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u175_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u175_s7_p1_m3_1", "外公", "wàigōng", "Kakek (dari ibu)"),
            MatchPairItem("u175_s7_p1_m3_2", "外婆", "wàipó", "Nenek (dari ibu)"),
            MatchPairItem("u175_s7_p1_m3_3", "格外", "géwài", "Sangat / luar biasa")
        )
    ),

    Exercise(
        id = "u175_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kakek (dari ibu)",
        sentenceWithBlank = "外公 (________)",
        targetHanzi = "外公",
        targetPinyin = "wàigōng",
        correctAnswer = "waigong",
        keyboardKeys = listOf("w", "a", "i", "g", "o", "n", "e", "u", "h", "s", "t", "l"),
        audioToSpeak = "外公"
    ),

    Exercise(
        id = "u175_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Nenek (dari ibu)",
        sentenceWithBlank = "外婆 (________)",
        targetHanzi = "外婆",
        targetPinyin = "wàipó",
        correctAnswer = "waipo",
        keyboardKeys = listOf("w", "a", "i", "p", "o", "e", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "外婆"
    ),

    Exercise(
        id = "u175_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 天气 格外 好。",
        targetPinyin = "Jīntiān tiānqì géwài hǎo.",
        targetTranslation = "Cuaca hari ini luar biasa bagus.",
        correctAnswer = "Cuaca hari ini luar biasa bagus.",
        audioToSpeak = "今天天气格外好。",
        options = listOf(
            "Cuaca hari ini luar biasa bagus.",
            "Silakan tuliskan nama hotel ini.",
            "Berapa kurs mata uang hari ini?",
            "Adik perempuan sudah diterima di universitas."
        )
    ),

    Exercise(
        id = "u175_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 很 爱 外婆。",
        targetPinyin = "Wǒ hěn ài wàipó.",
        targetTranslation = "Saya sangat menyayangi nenek.",
        correctAnswer = "Saya sangat menyayangi nenek.",
        illustrationRes = 0,
        audioToSpeak = "我很爱外婆。",
        options = listOf(
            "Saya sangat menyayangi nenek.",
            "Masalah kecil ini tidak boleh kita abaikan.",
            "Cuaca hari ini luar biasa bagus.",
            "Akhir pekan saya pergi mengunjungi kakek dan nenek."
        )
    ),

    Exercise(
        id = "u175_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Cuaca hari ini luar biasa bagus.",
        targetHanzi = "今天 天气 格外 好。",
        targetPinyin = "Jīntiān tiānqì géwài hǎo.",
        wordChips = listOf("好。:hǎo.", "今天:Jīntiān", "格外:géwài", "天气:tiānqì"),
        correctAnswer = "今天,天气,格外,好。",
        illustrationRes = 0,
        audioToSpeak = "今天天气格外好。"
    ),

    Exercise(
        id = "u175_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya sangat menyayangi nenek.",
        targetHanzi = "我 很 爱 外婆。",
        targetPinyin = "Wǒ hěn ài wàipó.",
        wordChips = listOf("很:hěn", "我:Wǒ", "爱:ài", "外婆。:wàipó."),
        correctAnswer = "我,很,爱,外婆。",
        audioToSpeak = "我很爱外婆。"
    )
)

val bab175Stage7Part2Exercises = listOf(
    Exercise(
        id = "u175_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外婆",
        targetPinyin = "wàipó",
        targetTranslation = "Nenek (dari ibu)",
        correctAnswer = "Nenek (dari ibu)",
        audioToSpeak = "外婆",
        pictureOptions = listOf(
            PictureOption("u175_s7_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u175_s7_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u175_s7_p2_opt1_1", "Nenek (dari ibu)", "", R.drawable.art_fam_grandmother, true),
            PictureOption("u175_s7_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u175_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "格外",
        targetPinyin = "géwài",
        targetTranslation = "Sangat / luar biasa",
        correctAnswer = "Sangat / luar biasa",
        audioToSpeak = "格外",
        pictureOptions = listOf(
            PictureOption("u175_s7_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u175_s7_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u175_s7_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u175_s7_p2_opt2_1", "Sangat / luar biasa", "", R.drawable.art_pos_out, true)
        )
    ),

    Exercise(
        id = "u175_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外公",
        targetPinyin = "wàigōng",
        targetTranslation = "Kakek (dari ibu)",
        correctAnswer = "Kakek (dari ibu)",
        audioToSpeak = "外公",
        pictureOptions = listOf(
            PictureOption("u175_s7_p2_q3_pc1_opt2", "Kakek (dari ibu)", "", R.drawable.art_fam_grandfather, true),
            PictureOption("u175_s7_p2_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u175_s7_p2_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u175_s7_p2_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u175_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u175_s7_p2_m3_1", "外公", "wàigōng", "Kakek (dari ibu)"),
            MatchPairItem("u175_s7_p2_m3_2", "外婆", "wàipó", "Nenek (dari ibu)"),
            MatchPairItem("u175_s7_p2_m3_3", "格外", "géwài", "Sangat / luar biasa")
        )
    ),

    Exercise(
        id = "u175_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Nenek (dari ibu)",
        sentenceWithBlank = "外婆 (________)",
        targetHanzi = "外婆",
        targetPinyin = "wàipó",
        correctAnswer = "waipo",
        keyboardKeys = listOf("w", "a", "i", "p", "o", "e", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "外婆"
    ),

    Exercise(
        id = "u175_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sangat / luar biasa",
        sentenceWithBlank = "格外 (________)",
        targetHanzi = "格外",
        targetPinyin = "géwài",
        correctAnswer = "gewai",
        keyboardKeys = listOf("g", "e", "w", "a", "i", "o", "u", "n", "h", "s", "t", "l"),
        audioToSpeak = "格外"
    ),

    Exercise(
        id = "u175_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 我 去看 外公 和 外婆。",
        targetPinyin = "Zhōumò wǒ qùkàn wàigōng hé wàipó.",
        targetTranslation = "Akhir pekan saya pergi mengunjungi kakek dan nenek.",
        correctAnswer = "Akhir pekan saya pergi mengunjungi kakek dan nenek.",
        audioToSpeak = "周末我去看外公和外婆。",
        options = listOf(
            "Akhir pekan saya pergi mengunjungi kakek dan nenek.",
            "Berapa kurs mata uang hari ini?",
            "Adik perempuan sudah diterima di universitas.",
            "Sebelum ke luar negeri saya mengecek kurs mata uang."
        )
    ),

    Exercise(
        id = "u175_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "看到 老朋友 我 心里 格外 高兴。",
        targetPinyin = "Kàndào lǎopéngyou wǒ xīnlǐ géwài gāoxìng.",
        targetTranslation = "Melihat teman lama hati saya luar biasa senang.",
        correctAnswer = "Melihat teman lama hati saya luar biasa senang.",
        illustrationRes = 0,
        audioToSpeak = "看到老朋友我心里格外高兴。",
        options = listOf(
            "Melihat teman lama hati saya luar biasa senang.",
            "Cuaca hari ini luar biasa bagus.",
            "Saya sangat menyayangi nenek.",
            "Akhir pekan saya pergi mengunjungi kakek dan nenek."
        )
    ),

    Exercise(
        id = "u175_s7_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir pekan saya pergi mengunjungi kakek dan nenek.",
        targetHanzi = "周末 我 去看 外公 和 外婆。",
        targetPinyin = "Zhōumò wǒ qùkàn wàigōng hé wàipó.",
        wordChips = listOf("去看:qùkàn", "外婆。:wàipó.", "和:hé", "外公:wàigōng", "我:wǒ", "周末:Zhōumò"),
        correctAnswer = "周末,我,去看,外公,和,外婆。",
        illustrationRes = 0,
        audioToSpeak = "周末我去看外公和外婆。"
    ),

    Exercise(
        id = "u175_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Melihat teman lama hati saya luar biasa senang.",
        targetHanzi = "看到 老朋友 我 心里 格外 高兴。",
        targetPinyin = "Kàndào lǎopéngyou wǒ xīnlǐ géwài gāoxìng.",
        wordChips = listOf("高兴。:gāoxìng.", "格外:géwài", "心里:xīnlǐ", "看到:Kàndào", "老朋友:lǎopéngyou", "我:wǒ"),
        correctAnswer = "看到,老朋友,我,心里,格外,高兴。",
        audioToSpeak = "看到老朋友我心里格外高兴。"
    )
)
