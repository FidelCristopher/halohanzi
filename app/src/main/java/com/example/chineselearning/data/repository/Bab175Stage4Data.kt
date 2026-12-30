package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab175Stage4Part1Exercises = listOf(
    Exercise(
        id = "u175_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这款手机外观很美。",
        targetPinyin = "Zhèkuǎn shǒujī wàiguān hěnměi.",
        targetTranslation = "Tampilan luar ponsel ini sangat cantik.",
        dialogueSpeakerText = "公司名称很好听。",
        dialogueSpeakerPinyin = "Gōngsī míngchēng hěn hǎotīng.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("外观:wàiguān", "这款:Zhèkuǎn", "很美。:hěnměi.", "手机:shǒujī"),
        correctAnswer = "这款,手机,外观,很美。",
        audioToSpeak = "这款手机外观很美。"
    ),
    Exercise(
        id = "u175_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "公司名称很好听。",
        targetPinyin = "Gōngsī míngchēng hěn hǎotīng.",
        targetTranslation = "Nama perusahaannya sangat enak didengar.",
        dialogueSpeakerText = "这款手机外观很美。",
        dialogueSpeakerPinyin = "Zhèkuǎn shǒujī wàiguān hěnměi.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("公司:Gōngsī", "好听。:hǎotīng.", "名称:míngchēng", "很:hěn"),
        correctAnswer = "公司,名称,很,好听。",
        audioToSpeak = "公司名称很好听。"
    ),
    Exercise(
        id = "u175_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这款手机外观很美。",
        targetPinyin = "Zhèkuǎn shǒujī wàiguān hěnměi.",
        targetTranslation = "Tampilan luar ponsel ini sangat cantik.",
        sentenceWithBlank = "____ 手机 外观 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这款:Zhèkuǎn", "很美。:hěnměi.", "外观:wàiguān", "手机:shǒujī"),
        correctAnswer = "这款,很美。",
        audioToSpeak = "这款手机外观很美。"
    ),
    Exercise(
        id = "u175_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "公司名称很好听。",
        targetPinyin = "Gōngsī míngchēng hěn hǎotīng.",
        targetTranslation = "Nama perusahaannya sangat enak didengar.",
        sentenceWithBlank = "____ 名称 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("公司:Gōngsī", "好听。:hǎotīng.", "名称:míngchēng", "很:hěn"),
        correctAnswer = "公司,好听。",
        audioToSpeak = "公司名称很好听。"
    ),
    Exercise(
        id = "u175_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "名称",
        targetPinyin = "míngchēng",
        targetTranslation = "Nama / sebutan",
        correctAnswer = "Nama / sebutan",
        audioToSpeak = "名称",
        pictureOptions = listOf(
            PictureOption("u175_s4_p1_opt1_1", "Nama / sebutan", "", R.drawable.art_eval_trophy, true),
            PictureOption("u175_s4_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u175_s4_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u175_s4_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u175_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外观",
        targetPinyin = "wàiguān",
        targetTranslation = "Tampilan luar / eksterior",
        correctAnswer = "Tampilan luar / eksterior",
        audioToSpeak = "外观",
        pictureOptions = listOf(
            PictureOption("u175_s4_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u175_s4_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u175_s4_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u175_s4_p1_opt2_1", "Tampilan luar / eksterior", "", R.drawable.art_pos_out, true)
        )
    ),

    Exercise(
        id = "u175_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外部",
        targetPinyin = "wàibù",
        targetTranslation = "Bagian luar / eksterior",
        correctAnswer = "Bagian luar / eksterior",
        audioToSpeak = "外部",
        pictureOptions = listOf(
            PictureOption("u175_s4_p1_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u175_s4_p1_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u175_s4_p1_q3_pc1_opt2", "Bagian luar / eksterior", "", R.drawable.art_pos_out, true),
            PictureOption("u175_s4_p1_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u175_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u175_s4_p1_m3_1", "名称", "míngchēng", "Nama / sebutan"),
            MatchPairItem("u175_s4_p1_m3_2", "外观", "wàiguān", "Tampilan luar / eksterior"),
            MatchPairItem("u175_s4_p1_m3_3", "外部", "wàibù", "Bagian luar / eksterior")
        )
    ),

    Exercise(
        id = "u175_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Nama / sebutan",
        sentenceWithBlank = "名称 (________)",
        targetHanzi = "名称",
        targetPinyin = "míngchēng",
        correctAnswer = "mingcheng",
        keyboardKeys = listOf("m", "i", "n", "g", "c", "h", "e", "a", "o", "u", "s", "t"),
        audioToSpeak = "名称"
    ),

    Exercise(
        id = "u175_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tampilan luar / eksterior",
        sentenceWithBlank = "外观 (________)",
        targetHanzi = "外观",
        targetPinyin = "wàiguān",
        correctAnswer = "waiguan",
        keyboardKeys = listOf("w", "a", "i", "g", "u", "n", "e", "o", "h", "s", "t", "l"),
        audioToSpeak = "外观"
    ),

    Exercise(
        id = "u175_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这款 手机 外观 很美。",
        targetPinyin = "Zhèkuǎn shǒujī wàiguān hěnměi.",
        targetTranslation = "Tampilan luar ponsel ini sangat cantik.",
        correctAnswer = "Tampilan luar ponsel ini sangat cantik.",
        audioToSpeak = "这款手机外观很美。",
        options = listOf(
            "Tampilan luar ponsel ini sangat cantik.",
            "Kami saling bertukar hadiah.",
            "Saya sangat suka bergaul dengan orang yang ramah.",
            "Setelah bertemu mereka saling bertukar kartu nama."
        )
    ),

    Exercise(
        id = "u175_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "公司 名称 很 好听。",
        targetPinyin = "Gōngsī míngchēng hěn hǎotīng.",
        targetTranslation = "Nama perusahaannya sangat enak didengar.",
        correctAnswer = "Nama perusahaannya sangat enak didengar.",
        illustrationRes = 0,
        audioToSpeak = "公司名称很好听。",
        options = listOf(
            "Nama perusahaannya sangat enak didengar.",
            "Silakan tuliskan nama hotel ini.",
            "Berapa kurs mata uang hari ini?",
            "Adik perempuan sudah diterima di universitas."
        )
    ),

    Exercise(
        id = "u175_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tampilan luar ponsel ini sangat cantik.",
        targetHanzi = "这款 手机 外观 很美。",
        targetPinyin = "Zhèkuǎn shǒujī wàiguān hěnměi.",
        wordChips = listOf("外观:wàiguān", "这款:Zhèkuǎn", "很美。:hěnměi.", "手机:shǒujī"),
        correctAnswer = "这款,手机,外观,很美。",
        illustrationRes = 0,
        audioToSpeak = "这款手机外观很美。"
    ),

    Exercise(
        id = "u175_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Nama perusahaannya sangat enak didengar.",
        targetHanzi = "公司 名称 很 好听。",
        targetPinyin = "Gōngsī míngchēng hěn hǎotīng.",
        wordChips = listOf("公司:Gōngsī", "好听。:hǎotīng.", "名称:míngchēng", "很:hěn"),
        correctAnswer = "公司,名称,很,好听。",
        audioToSpeak = "公司名称很好听。"
    )
)

val bab175Stage4Part2Exercises = listOf(
    Exercise(
        id = "u175_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外观",
        targetPinyin = "wàiguān",
        targetTranslation = "Tampilan luar / eksterior",
        correctAnswer = "Tampilan luar / eksterior",
        audioToSpeak = "外观",
        pictureOptions = listOf(
            PictureOption("u175_s4_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u175_s4_p2_opt1_1", "Tampilan luar / eksterior", "", R.drawable.art_pos_out, true),
            PictureOption("u175_s4_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u175_s4_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u175_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外部",
        targetPinyin = "wàibù",
        targetTranslation = "Bagian luar / eksterior",
        correctAnswer = "Bagian luar / eksterior",
        audioToSpeak = "外部",
        pictureOptions = listOf(
            PictureOption("u175_s4_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u175_s4_p2_opt2_1", "Bagian luar / eksterior", "", R.drawable.art_pos_out, true),
            PictureOption("u175_s4_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u175_s4_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u175_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "名称",
        targetPinyin = "míngchēng",
        targetTranslation = "Nama / sebutan",
        correctAnswer = "Nama / sebutan",
        audioToSpeak = "名称",
        pictureOptions = listOf(
            PictureOption("u175_s4_p2_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u175_s4_p2_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u175_s4_p2_q3_pc1_opt4", "Nama / sebutan", "", R.drawable.art_eval_trophy, true),
            PictureOption("u175_s4_p2_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u175_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u175_s4_p2_m3_1", "名称", "míngchēng", "Nama / sebutan"),
            MatchPairItem("u175_s4_p2_m3_2", "外观", "wàiguān", "Tampilan luar / eksterior"),
            MatchPairItem("u175_s4_p2_m3_3", "外部", "wàibù", "Bagian luar / eksterior")
        )
    ),

    Exercise(
        id = "u175_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tampilan luar / eksterior",
        sentenceWithBlank = "外观 (________)",
        targetHanzi = "外观",
        targetPinyin = "wàiguān",
        correctAnswer = "waiguan",
        keyboardKeys = listOf("w", "a", "i", "g", "u", "n", "e", "o", "h", "s", "t", "l"),
        audioToSpeak = "外观"
    ),

    Exercise(
        id = "u175_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bagian luar / eksterior",
        sentenceWithBlank = "外部 (________)",
        targetHanzi = "外部",
        targetPinyin = "wàibù",
        correctAnswer = "waibu",
        keyboardKeys = listOf("w", "a", "i", "b", "u", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "外部"
    ),

    Exercise(
        id = "u175_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "房子 外部 刚刚 刷 了 新漆。",
        targetPinyin = "Fángzi wàibù gānggāng shuā le xīnqī.",
        targetTranslation = "Bagian luar rumah baru saja dicat baru.",
        correctAnswer = "Bagian luar rumah baru saja dicat baru.",
        audioToSpeak = "房子外部刚刚刷了新漆。",
        options = listOf(
            "Bagian luar rumah baru saja dicat baru.",
            "Saya sangat suka bergaul dengan orang yang ramah.",
            "Setelah bertemu mereka saling bertukar kartu nama.",
            "Tampilan luar ponsel ini sangat cantik."
        )
    ),

    Exercise(
        id = "u175_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 写下 这家 酒店 的 名称。",
        targetPinyin = "Qǐng xiěxià zhèjiā jiǔdiàn de míngchēng.",
        targetTranslation = "Silakan tuliskan nama hotel ini.",
        correctAnswer = "Silakan tuliskan nama hotel ini.",
        illustrationRes = 0,
        audioToSpeak = "请写下这家酒店的名称。",
        options = listOf(
            "Silakan tuliskan nama hotel ini.",
            "Berapa kurs mata uang hari ini?",
            "Adik perempuan sudah diterima di universitas.",
            "Sebelum ke luar negeri saya mengecek kurs mata uang."
        )
    ),

    Exercise(
        id = "u175_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bagian luar rumah baru saja dicat baru.",
        targetHanzi = "房子 外部 刚刚 刷 了 新漆。",
        targetPinyin = "Fángzi wàibù gānggāng shuā le xīnqī.",
        wordChips = listOf("外部:wàibù", "刚刚:gānggāng", "房子:Fángzi", "新漆。:xīnqī.", "了:le", "刷:shuā"),
        correctAnswer = "房子,外部,刚刚,刷,了,新漆。",
        illustrationRes = 0,
        audioToSpeak = "房子外部刚刚刷了新漆。"
    ),

    Exercise(
        id = "u175_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Silakan tuliskan nama hotel ini.",
        targetHanzi = "请 写下 这家 酒店 的 名称。",
        targetPinyin = "Qǐng xiěxià zhèjiā jiǔdiàn de míngchēng.",
        wordChips = listOf("的:de", "这家:zhèjiā", "酒店:jiǔdiàn", "写下:xiěxià", "名称。:míngchēng.", "请:Qǐng"),
        correctAnswer = "请,写下,这家,酒店,的,名称。",
        audioToSpeak = "请写下这家酒店的名称。"
    )
)
