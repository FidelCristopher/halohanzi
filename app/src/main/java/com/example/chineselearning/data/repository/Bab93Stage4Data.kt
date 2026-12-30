package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab93Stage4Part1Exercises = listOf(
    Exercise(
        id = "u93_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "河水一直往前流。",
        targetPinyin = "Héshuǐ yìzhí wǎng qián liú.",
        targetTranslation = "Air sungai terus mengalir ke depan.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("一直:yìzhí", "河水:Héshuǐ", "流。:liú.", "前:qián", "往:wǎng"),
        correctAnswer = "河水,一直,往,前,流。",
        audioToSpeak = "河水一直往前流。"
    ),
    Exercise(
        id = "u93_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请留下你的电话。",
        targetPinyin = "Qǐng liúxia nǐ de diànhuà.",
        targetTranslation = "Silakan tinggalkan nomor teleponmu.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("留下:liúxia", "你:nǐ", "请:Qǐng", "的:de", "电话。:diànhuà."),
        correctAnswer = "请,留下,你,的,电话。",
        audioToSpeak = "请留下你的电话。"
    ),
    Exercise(
        id = "u93_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "河水一直往前流。",
        targetPinyin = "Héshuǐ yìzhí wǎng qián liú.",
        targetTranslation = "Air sungai terus mengalir ke depan.",
        sentenceWithBlank = "____ 一直 往 前 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("河水:Héshuǐ", "流。:liú.", "一直:yìzhí", "前:qián"),
        correctAnswer = "河水,流。",
        audioToSpeak = "河水一直往前流。"
    ),
    Exercise(
        id = "u93_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请留下你的电话。",
        targetPinyin = "Qǐng liúxia nǐ de diànhuà.",
        targetTranslation = "Silakan tinggalkan nomor teleponmu.",
        sentenceWithBlank = "____ 留下 你 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "电话。:diànhuà.", "留下:liúxia", "你:nǐ"),
        correctAnswer = "请,电话。",
        audioToSpeak = "请留下你的电话。"
    ),
    Exercise(
        id = "u93_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "留",
        targetPinyin = "liú",
        targetTranslation = "Menyimpan / tinggal",
        correctAnswer = "Menyimpan / tinggal",
        audioToSpeak = "留",
        pictureOptions = listOf(
            PictureOption("u93_s4_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u93_s4_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u93_s4_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u93_s4_p1_opt1_1", "Menyimpan / tinggal", "", R.drawable.art_tour_hotel, true)
        )
    ),

    Exercise(
        id = "u93_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "留下",
        targetPinyin = "liúxia",
        targetTranslation = "Meninggalkan / mewariskan",
        correctAnswer = "Meninggalkan / mewariskan",
        audioToSpeak = "留下",
        pictureOptions = listOf(
            PictureOption("u93_s4_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u93_s4_p1_opt2_1", "Meninggalkan / mewariskan", "", R.drawable.art_pos_down, true),
            PictureOption("u93_s4_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u93_s4_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u93_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "流",
        targetPinyin = "liú",
        targetTranslation = "Mengalir",
        correctAnswer = "Mengalir",
        audioToSpeak = "流",
        pictureOptions = listOf(
            PictureOption("u93_s4_p1_q3_pc1_opt2", "Mengalir", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u93_s4_p1_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u93_s4_p1_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u93_s4_p1_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u93_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u93_s4_p1_m3_1", "留", "liú", "Menyimpan / tinggal"),
            MatchPairItem("u93_s4_p1_m3_2", "留下", "liúxia", "Meninggalkan / mewariskan"),
            MatchPairItem("u93_s4_p1_m3_3", "流", "liú", "Mengalir")
        )
    ),

    Exercise(
        id = "u93_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menyimpan / tinggal",
        sentenceWithBlank = "留 (________)",
        targetHanzi = "留",
        targetPinyin = "liú",
        correctAnswer = "liu",
        keyboardKeys = listOf("l", "i", "u", "a", "e", "o", "n", "g", "h", "s", "t", "m"),
        audioToSpeak = "留"
    ),

    Exercise(
        id = "u93_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Meninggalkan / mewariskan",
        sentenceWithBlank = "留下 (________)",
        targetHanzi = "留下",
        targetPinyin = "liúxia",
        correctAnswer = "liuxia",
        keyboardKeys = listOf("l", "i", "u", "x", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "留下"
    ),

    Exercise(
        id = "u93_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "河水 一直 往 前 流。",
        targetPinyin = "Héshuǐ yìzhí wǎng qián liú.",
        targetTranslation = "Air sungai terus mengalir ke depan.",
        correctAnswer = "Air sungai terus mengalir ke depan.",
        audioToSpeak = "河水一直往前流。",
        options = listOf(
            "Air sungai terus mengalir ke depan.",
            "Tiongkok memiliki banyak suku bangsa.",
            "Hanya sebagian kecil orang yang tahu hal ini.",
            "Antar suku bangsa yang berbeda bisa lebih banyak berkomunikasi."
        )
    ),

    Exercise(
        id = "u93_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 留下 你 的 电话。",
        targetPinyin = "Qǐng liúxia nǐ de diànhuà.",
        targetTranslation = "Silakan tinggalkan nomor teleponmu.",
        correctAnswer = "Silakan tinggalkan nomor teleponmu.",
        illustrationRes = 0,
        audioToSpeak = "请留下你的电话。",
        options = listOf(
            "Silakan tinggalkan nomor teleponmu.",
            "Perjalanan kali ini meninggalkan kesan baik.",
            "Saya percaya diri pada diri sendiri.",
            "Pertama-tama kita harus bersiap dengan baik."
        )
    ),

    Exercise(
        id = "u93_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Air sungai terus mengalir ke depan.",
        targetHanzi = "河水 一直 往 前 流。",
        targetPinyin = "Héshuǐ yìzhí wǎng qián liú.",
        wordChips = listOf("一直:yìzhí", "河水:Héshuǐ", "流。:liú.", "前:qián", "往:wǎng"),
        correctAnswer = "河水,一直,往,前,流。",
        illustrationRes = 0,
        audioToSpeak = "河水一直往前流。"
    ),

    Exercise(
        id = "u93_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Silakan tinggalkan nomor teleponmu.",
        targetHanzi = "请 留下 你 的 电话。",
        targetPinyin = "Qǐng liúxia nǐ de diànhuà.",
        wordChips = listOf("留下:liúxia", "你:nǐ", "请:Qǐng", "的:de", "电话。:diànhuà."),
        correctAnswer = "请,留下,你,的,电话。",
        audioToSpeak = "请留下你的电话。"
    )
)

val bab93Stage4Part2Exercises = listOf(
    Exercise(
        id = "u93_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "留下",
        targetPinyin = "liúxia",
        targetTranslation = "Meninggalkan / mewariskan",
        correctAnswer = "Meninggalkan / mewariskan",
        audioToSpeak = "留下",
        pictureOptions = listOf(
            PictureOption("u93_s4_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u93_s4_p2_opt1_1", "Meninggalkan / mewariskan", "", R.drawable.art_pos_down, true),
            PictureOption("u93_s4_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u93_s4_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u93_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "流",
        targetPinyin = "liú",
        targetTranslation = "Mengalir",
        correctAnswer = "Mengalir",
        audioToSpeak = "流",
        pictureOptions = listOf(
            PictureOption("u93_s4_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u93_s4_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u93_s4_p2_opt2_1", "Mengalir", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u93_s4_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u93_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "留",
        targetPinyin = "liú",
        targetTranslation = "Menyimpan / tinggal",
        correctAnswer = "Menyimpan / tinggal",
        audioToSpeak = "留",
        pictureOptions = listOf(
            PictureOption("u93_s4_p2_q3_pc1_opt1", "Menyimpan / tinggal", "", R.drawable.art_tour_hotel, true),
            PictureOption("u93_s4_p2_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u93_s4_p2_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u93_s4_p2_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u93_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u93_s4_p2_m3_1", "留", "liú", "Menyimpan / tinggal"),
            MatchPairItem("u93_s4_p2_m3_2", "留下", "liúxia", "Meninggalkan / mewariskan"),
            MatchPairItem("u93_s4_p2_m3_3", "流", "liú", "Mengalir")
        )
    ),

    Exercise(
        id = "u93_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Meninggalkan / mewariskan",
        sentenceWithBlank = "留下 (________)",
        targetHanzi = "留下",
        targetPinyin = "liúxia",
        correctAnswer = "liuxia",
        keyboardKeys = listOf("l", "i", "u", "x", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "留下"
    ),

    Exercise(
        id = "u93_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengalir",
        sentenceWithBlank = "流 (________)",
        targetHanzi = "流",
        targetPinyin = "liú",
        correctAnswer = "liu",
        keyboardKeys = listOf("l", "i", "u", "a", "e", "o", "n", "g", "h", "s", "t", "m"),
        audioToSpeak = "流"
    ),

    Exercise(
        id = "u93_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 给 我 留 杯 茶。",
        targetPinyin = "Qǐng gěi wǒ liú bēi chá.",
        targetTranslation = "Tolong sisakan secangkir teh untuk saya.",
        correctAnswer = "Tolong sisakan secangkir teh untuk saya.",
        audioToSpeak = "请给我留杯茶。",
        options = listOf(
            "Tolong sisakan secangkir teh untuk saya.",
            "Hanya sebagian kecil orang yang tahu hal ini.",
            "Antar suku bangsa yang berbeda bisa lebih banyak berkomunikasi.",
            "Air sungai terus mengalir ke depan."
        )
    ),

    Exercise(
        id = "u93_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 次 旅行 留下 好 印象。",
        targetPinyin = "Zhè cì lǚxíng liúxia hǎo yìnxiàng.",
        targetTranslation = "Perjalanan kali ini meninggalkan kesan baik.",
        correctAnswer = "Perjalanan kali ini meninggalkan kesan baik.",
        illustrationRes = 0,
        audioToSpeak = "这次旅行留下好印象。",
        options = listOf(
            "Perjalanan kali ini meninggalkan kesan baik.",
            "Saya percaya diri pada diri sendiri.",
            "Pertama-tama kita harus bersiap dengan baik.",
            "Ini adalah pengalaman yang tak terlupakan."
        )
    ),

    Exercise(
        id = "u93_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong sisakan secangkir teh untuk saya.",
        targetHanzi = "请 给 我 留 杯 茶。",
        targetPinyin = "Qǐng gěi wǒ liú bēi chá.",
        wordChips = listOf("请:Qǐng", "茶。:chá.", "杯:bēi", "留:liú", "给:gěi", "我:wǒ"),
        correctAnswer = "请,给,我,留,杯,茶。",
        illustrationRes = 0,
        audioToSpeak = "请给我留杯茶。"
    ),

    Exercise(
        id = "u93_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Perjalanan kali ini meninggalkan kesan baik.",
        targetHanzi = "这 次 旅行 留下 好 印象。",
        targetPinyin = "Zhè cì lǚxíng liúxia hǎo yìnxiàng.",
        wordChips = listOf("留下:liúxia", "这:Zhè", "好:hǎo", "印象。:yìnxiàng.", "旅行:lǚxíng", "次:cì"),
        correctAnswer = "这,次,旅行,留下,好,印象。",
        audioToSpeak = "这次旅行留下好印象。"
    )
)
