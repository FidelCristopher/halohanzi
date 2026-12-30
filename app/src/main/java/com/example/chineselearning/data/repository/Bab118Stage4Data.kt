package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab118Stage4Part1Exercises = listOf(
    Exercise(
        id = "u118_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她的身材很好。",
        targetPinyin = "Tāde shēncái hěn hǎo.",
        targetTranslation = "Postur tubuhnya sangat bagus.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("好。:hǎo.", "她的:Tāde", "身材:shēncái", "很:hěn"),
        correctAnswer = "她的,身材,很,好。",
        audioToSpeak = "她的身材很好。"
    ),
    Exercise(
        id = "u118_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这把尺子二十厘米。",
        targetPinyin = "Zhè bǎ chǐzi èrshí límǐ.",
        targetTranslation = "Penggaris ini panjangnya dua puluh sentimeter.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("二十:èrshí", "这:Zhè", "把:bǎ", "尺子:chǐzi", "厘米。:límǐ."),
        correctAnswer = "这,把,尺子,二十,厘米。",
        audioToSpeak = "这把尺子二十厘米。"
    ),
    Exercise(
        id = "u118_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她的身材很好。",
        targetPinyin = "Tāde shēncái hěn hǎo.",
        targetTranslation = "Postur tubuhnya sangat bagus.",
        sentenceWithBlank = "____ 身材 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她的:Tāde", "好。:hǎo.", "身材:shēncái", "很:hěn"),
        correctAnswer = "她的,好。",
        audioToSpeak = "她的身材很好。"
    ),
    Exercise(
        id = "u118_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这把尺子二十厘米。",
        targetPinyin = "Zhè bǎ chǐzi èrshí límǐ.",
        targetTranslation = "Penggaris ini panjangnya dua puluh sentimeter.",
        sentenceWithBlank = "____ 把 尺子 二十 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "厘米。:límǐ.", "二十:èrshí", "把:bǎ"),
        correctAnswer = "这,厘米。",
        audioToSpeak = "这把尺子二十厘米。"
    ),
    Exercise(
        id = "u118_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "身材",
        targetPinyin = "shēncái",
        targetTranslation = "Postur / bentuk tubuh",
        correctAnswer = "Postur / bentuk tubuh",
        audioToSpeak = "身材",
        pictureOptions = listOf(
            PictureOption("u118_s4_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u118_s4_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u118_s4_p1_opt1_1", "Postur / bentuk tubuh", "", R.drawable.art_med_healthy, true),
            PictureOption("u118_s4_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u118_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "厘米",
        targetPinyin = "límǐ",
        targetTranslation = "Sentimeter",
        correctAnswer = "Sentimeter",
        audioToSpeak = "厘米",
        pictureOptions = listOf(
            PictureOption("u118_s4_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u118_s4_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u118_s4_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u118_s4_p1_opt2_1", "Sentimeter", "", R.drawable.art_food_rice, true)
        )
    ),

    Exercise(
        id = "u118_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "上下",
        targetPinyin = "shàngxià",
        targetTranslation = "Atas bawah / sekitar",
        correctAnswer = "Atas bawah / sekitar",
        audioToSpeak = "上下",
        pictureOptions = listOf(
            PictureOption("u118_s4_p1_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u118_s4_p1_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u118_s4_p1_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u118_s4_p1_q3_pc1_opt2", "Atas bawah / sekitar", "", R.drawable.art_pos_down, true)
        )
    ),
    Exercise(
        id = "u118_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u118_s4_p1_m3_1", "身材", "shēncái", "Postur / bentuk tubuh"),
            MatchPairItem("u118_s4_p1_m3_2", "厘米", "límǐ", "Sentimeter"),
            MatchPairItem("u118_s4_p1_m3_3", "上下", "shàngxià", "Atas bawah / sekitar")
        )
    ),

    Exercise(
        id = "u118_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Postur / bentuk tubuh",
        sentenceWithBlank = "身材 (________)",
        targetHanzi = "身材",
        targetPinyin = "shēncái",
        correctAnswer = "shencai",
        keyboardKeys = listOf("s", "h", "e", "n", "c", "a", "i", "o", "u", "g", "t", "l"),
        audioToSpeak = "身材"
    ),

    Exercise(
        id = "u118_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sentimeter",
        sentenceWithBlank = "厘米 (________)",
        targetHanzi = "厘米",
        targetPinyin = "límǐ",
        correctAnswer = "limi",
        keyboardKeys = listOf("l", "i", "m", "a", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "厘米"
    ),

    Exercise(
        id = "u118_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她的 身材 很 好。",
        targetPinyin = "Tāde shēncái hěn hǎo.",
        targetTranslation = "Postur tubuhnya sangat bagus.",
        correctAnswer = "Postur tubuhnya sangat bagus.",
        audioToSpeak = "她的身材很好。",
        options = listOf(
            "Postur tubuhnya sangat bagus.",
            "Sepiring tahu ini sangat enak.",
            "Ayah suka sarapan cakwe dengan susu kedelai.",
            "Sup tahu buatan ibu sangat lezat."
        )
    ),

    Exercise(
        id = "u118_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 把 尺子 二十 厘米。",
        targetPinyin = "Zhè bǎ chǐzi èrshí límǐ.",
        targetTranslation = "Penggaris ini panjangnya dua puluh sentimeter.",
        correctAnswer = "Penggaris ini panjangnya dua puluh sentimeter.",
        illustrationRes = 0,
        audioToSpeak = "这把尺子二十厘米。",
        options = listOf(
            "Penggaris ini panjangnya dua puluh sentimeter.",
            "Berlari setiap hari dapat menjaga bentuk tubuh yang baik.",
            "Ayah akhir-akhir ini sangat sibuk.",
            "Kereta berhenti sepuluh menit."
        )
    ),

    Exercise(
        id = "u118_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Postur tubuhnya sangat bagus.",
        targetHanzi = "她的 身材 很 好。",
        targetPinyin = "Tāde shēncái hěn hǎo.",
        wordChips = listOf("好。:hǎo.", "她的:Tāde", "身材:shēncái", "很:hěn"),
        correctAnswer = "她的,身材,很,好。",
        illustrationRes = 0,
        audioToSpeak = "她的身材很好。"
    ),

    Exercise(
        id = "u118_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Penggaris ini panjangnya dua puluh sentimeter.",
        targetHanzi = "这 把 尺子 二十 厘米。",
        targetPinyin = "Zhè bǎ chǐzi èrshí límǐ.",
        wordChips = listOf("二十:èrshí", "这:Zhè", "把:bǎ", "尺子:chǐzi", "厘米。:límǐ."),
        correctAnswer = "这,把,尺子,二十,厘米。",
        audioToSpeak = "这把尺子二十厘米。"
    )
)

val bab118Stage4Part2Exercises = listOf(
    Exercise(
        id = "u118_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "厘米",
        targetPinyin = "límǐ",
        targetTranslation = "Sentimeter",
        correctAnswer = "Sentimeter",
        audioToSpeak = "厘米",
        pictureOptions = listOf(
            PictureOption("u118_s4_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u118_s4_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u118_s4_p2_opt1_1", "Sentimeter", "", R.drawable.art_food_rice, true),
            PictureOption("u118_s4_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u118_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "上下",
        targetPinyin = "shàngxià",
        targetTranslation = "Atas bawah / sekitar",
        correctAnswer = "Atas bawah / sekitar",
        audioToSpeak = "上下",
        pictureOptions = listOf(
            PictureOption("u118_s4_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u118_s4_p2_opt2_1", "Atas bawah / sekitar", "", R.drawable.art_pos_down, true),
            PictureOption("u118_s4_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u118_s4_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u118_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "身材",
        targetPinyin = "shēncái",
        targetTranslation = "Postur / bentuk tubuh",
        correctAnswer = "Postur / bentuk tubuh",
        audioToSpeak = "身材",
        pictureOptions = listOf(
            PictureOption("u118_s4_p2_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u118_s4_p2_q3_pc1_opt2", "Postur / bentuk tubuh", "", R.drawable.art_med_healthy, true),
            PictureOption("u118_s4_p2_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u118_s4_p2_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u118_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u118_s4_p2_m3_1", "身材", "shēncái", "Postur / bentuk tubuh"),
            MatchPairItem("u118_s4_p2_m3_2", "厘米", "límǐ", "Sentimeter"),
            MatchPairItem("u118_s4_p2_m3_3", "上下", "shàngxià", "Atas bawah / sekitar")
        )
    ),

    Exercise(
        id = "u118_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sentimeter",
        sentenceWithBlank = "厘米 (________)",
        targetHanzi = "厘米",
        targetPinyin = "límǐ",
        correctAnswer = "limi",
        keyboardKeys = listOf("l", "i", "m", "a", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "厘米"
    ),

    Exercise(
        id = "u118_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Atas bawah / sekitar",
        sentenceWithBlank = "上下 (________)",
        targetHanzi = "上下",
        targetPinyin = "shàngxià",
        correctAnswer = "shangxia",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "x", "i", "e", "o", "u", "t", "l"),
        audioToSpeak = "上下"
    ),

    Exercise(
        id = "u118_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 大概 三十 岁 上下。",
        targetPinyin = "Tā dàgài sānshí suì shàngxià.",
        targetTranslation = "Usianya kira-kira sekitar tiga puluh tahun.",
        correctAnswer = "Usianya kira-kira sekitar tiga puluh tahun.",
        audioToSpeak = "他大概三十岁上下。",
        options = listOf(
            "Usianya kira-kira sekitar tiga puluh tahun.",
            "Ayah suka sarapan cakwe dengan susu kedelai.",
            "Sup tahu buatan ibu sangat lezat.",
            "Postur tubuhnya sangat bagus."
        )
    ),

    Exercise(
        id = "u118_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "每天 跑步 可以 保持 好 身材。",
        targetPinyin = "Měitiān pǎobù kěyǐ bǎochí hǎo shēncái.",
        targetTranslation = "Berlari setiap hari dapat menjaga bentuk tubuh yang baik.",
        correctAnswer = "Berlari setiap hari dapat menjaga bentuk tubuh yang baik.",
        illustrationRes = 0,
        audioToSpeak = "每天跑步可以保持好身材。",
        options = listOf(
            "Berlari setiap hari dapat menjaga bentuk tubuh yang baik.",
            "Ayah akhir-akhir ini sangat sibuk.",
            "Kereta berhenti sepuluh menit.",
            "Kami singgah di kota ini selama tiga hari."
        )
    ),

    Exercise(
        id = "u118_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Usianya kira-kira sekitar tiga puluh tahun.",
        targetHanzi = "他 大概 三十 岁 上下。",
        targetPinyin = "Tā dàgài sānshí suì shàngxià.",
        wordChips = listOf("他:Tā", "岁:suì", "大概:dàgài", "三十:sānshí", "上下。:shàngxià."),
        correctAnswer = "他,大概,三十,岁,上下。",
        illustrationRes = 0,
        audioToSpeak = "他大概三十岁上下。"
    ),

    Exercise(
        id = "u118_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Berlari setiap hari dapat menjaga bentuk tubuh yang baik.",
        targetHanzi = "每天 跑步 可以 保持 好 身材。",
        targetPinyin = "Měitiān pǎobù kěyǐ bǎochí hǎo shēncái.",
        wordChips = listOf("保持:bǎochí", "每天:Měitiān", "好:hǎo", "跑步:pǎobù", "身材。:shēncái.", "可以:kěyǐ"),
        correctAnswer = "每天,跑步,可以,保持,好,身材。",
        audioToSpeak = "每天跑步可以保持好身材。"
    )
)
