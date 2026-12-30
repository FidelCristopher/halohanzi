package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab181Stage1Part1Exercises = listOf(
    Exercise(
        id = "u181_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "时间已经确定了。",
        targetPinyin = "Shíjiān yǐjīng quèdìng le.",
        targetTranslation = "Waktunya sudah dipastikan.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("了。:le.", "已经:yǐjīng", "确定:quèdìng", "时间:Shíjiān"),
        correctAnswer = "时间,已经,确定,了。",
        audioToSpeak = "时间已经确定了。"
    ),
    Exercise(
        id = "u181_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "努力必有收获。",
        targetPinyin = "Nǔlì bì yǒu shōuhuò.",
        targetTranslation = "Usaha pasti ada hasilnya.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("收获。:shōuhuò.", "必:bì", "有:yǒu", "努力:Nǔlì"),
        correctAnswer = "努力,必,有,收获。",
        audioToSpeak = "努力必有收获。"
    ),
    Exercise(
        id = "u181_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "时间已经确定了。",
        targetPinyin = "Shíjiān yǐjīng quèdìng le.",
        targetTranslation = "Waktunya sudah dipastikan.",
        sentenceWithBlank = "____ 已经 确定 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("时间:Shíjiān", "了。:le.", "已经:yǐjīng", "确定:quèdìng"),
        correctAnswer = "时间,了。",
        audioToSpeak = "时间已经确定了。"
    ),
    Exercise(
        id = "u181_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "努力必有收获。",
        targetPinyin = "Nǔlì bì yǒu shōuhuò.",
        targetTranslation = "Usaha pasti ada hasilnya.",
        sentenceWithBlank = "____ 必 有 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("努力:Nǔlì", "收获。:shōuhuò.", "必:bì", "有:yǒu"),
        correctAnswer = "努力,收获。",
        audioToSpeak = "努力必有收获。"
    ),
    Exercise(
        id = "u181_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "必",
        targetPinyin = "bì",
        targetTranslation = "pasti, niscaya",
        correctAnswer = "pasti, niscaya",
        audioToSpeak = "必",
        pictureOptions = listOf(
            PictureOption("u181_s1_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u181_s1_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u181_s1_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u181_s1_p1_opt1_1", "pasti, niscaya", "", R.drawable.art_edu_exam_test, true)
        )
    ),

    Exercise(
        id = "u181_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "必然",
        targetPinyin = "bìrán",
        targetTranslation = "pasti, tak terelakkan",
        correctAnswer = "pasti, tak terelakkan",
        audioToSpeak = "必然",
        pictureOptions = listOf(
            PictureOption("u181_s1_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u181_s1_p1_opt2_1", "pasti, tak terelakkan", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u181_s1_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u181_s1_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u181_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "确定",
        targetPinyin = "quèdìng",
        targetTranslation = "pasti, memastikan",
        correctAnswer = "pasti, memastikan",
        audioToSpeak = "确定",
        pictureOptions = listOf(
            PictureOption("u181_s1_p1_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u181_s1_p1_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u181_s1_p1_q3_pc1_opt4", "pasti, memastikan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u181_s1_p1_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u181_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u181_s1_p1_m3_1", "必", "bì", "pasti, niscaya"),
            MatchPairItem("u181_s1_p1_m3_2", "必然", "bìrán", "pasti, tak terelakkan"),
            MatchPairItem("u181_s1_p1_m3_3", "确定", "quèdìng", "pasti, memastikan")
        )
    ),

    Exercise(
        id = "u181_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pasti, niscaya",
        sentenceWithBlank = "必 (________)",
        targetHanzi = "必",
        targetPinyin = "bì",
        correctAnswer = "bi",
        keyboardKeys = listOf("b", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "必"
    ),

    Exercise(
        id = "u181_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pasti, tak terelakkan",
        sentenceWithBlank = "必然 (________)",
        targetHanzi = "必然",
        targetPinyin = "bìrán",
        correctAnswer = "biran",
        keyboardKeys = listOf("b", "i", "r", "a", "n", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "必然"
    ),

    Exercise(
        id = "u181_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "时间 已经 确定 了。",
        targetPinyin = "Shíjiān yǐjīng quèdìng le.",
        targetTranslation = "Waktunya sudah dipastikan.",
        correctAnswer = "Waktunya sudah dipastikan.",
        audioToSpeak = "时间已经确定了。",
        options = listOf(
            "Waktunya sudah dipastikan.",
            "Ia memang sangat pintar.",
            "Hari ini benar-benar terlalu panas.",
            "Hal ini sama sekali tidak ada masalah."
        )
    ),

    Exercise(
        id = "u181_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "努力 必 有 收获。",
        targetPinyin = "Nǔlì bì yǒu shōuhuò.",
        targetTranslation = "Usaha pasti ada hasilnya.",
        correctAnswer = "Usaha pasti ada hasilnya.",
        illustrationRes = 0,
        audioToSpeak = "努力必有收获。",
        options = listOf(
            "Usaha pasti ada hasilnya.",
            "Hal ini sama sekali tidak ada masalah.",
            "Masakan restoran ini memang enak.",
            "Besok mungkin akan turun hujan."
        )
    ),

    Exercise(
        id = "u181_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Waktunya sudah dipastikan.",
        targetHanzi = "时间 已经 确定 了。",
        targetPinyin = "Shíjiān yǐjīng quèdìng le.",
        wordChips = listOf("了。:le.", "已经:yǐjīng", "确定:quèdìng", "时间:Shíjiān"),
        correctAnswer = "时间,已经,确定,了。",
        illustrationRes = 0,
        audioToSpeak = "时间已经确定了。"
    ),

    Exercise(
        id = "u181_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Usaha pasti ada hasilnya.",
        targetHanzi = "努力 必 有 收获。",
        targetPinyin = "Nǔlì bì yǒu shōuhuò.",
        wordChips = listOf("收获。:shōuhuò.", "必:bì", "有:yǒu", "努力:Nǔlì"),
        correctAnswer = "努力,必,有,收获。",
        audioToSpeak = "努力必有收获。"
    )
)

val bab181Stage1Part2Exercises = listOf(
    Exercise(
        id = "u181_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "必然",
        targetPinyin = "bìrán",
        targetTranslation = "pasti, tak terelakkan",
        correctAnswer = "pasti, tak terelakkan",
        audioToSpeak = "必然",
        pictureOptions = listOf(
            PictureOption("u181_s1_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u181_s1_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u181_s1_p2_opt1_1", "pasti, tak terelakkan", "", R.drawable.art_digi_camera, true),
            PictureOption("u181_s1_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u181_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "确定",
        targetPinyin = "quèdìng",
        targetTranslation = "pasti, memastikan",
        correctAnswer = "pasti, memastikan",
        audioToSpeak = "确定",
        pictureOptions = listOf(
            PictureOption("u181_s1_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u181_s1_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u181_s1_p2_opt2_1", "pasti, memastikan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u181_s1_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u181_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "必",
        targetPinyin = "bì",
        targetTranslation = "pasti, niscaya",
        correctAnswer = "pasti, niscaya",
        audioToSpeak = "必",
        pictureOptions = listOf(
            PictureOption("u181_s1_p2_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u181_s1_p2_q3_pc1_opt3", "pasti, niscaya", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u181_s1_p2_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u181_s1_p2_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u181_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u181_s1_p2_m3_1", "必", "bì", "pasti, niscaya"),
            MatchPairItem("u181_s1_p2_m3_2", "必然", "bìrán", "pasti, tak terelakkan"),
            MatchPairItem("u181_s1_p2_m3_3", "确定", "quèdìng", "pasti, memastikan")
        )
    ),

    Exercise(
        id = "u181_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pasti, tak terelakkan",
        sentenceWithBlank = "必然 (________)",
        targetHanzi = "必然",
        targetPinyin = "bìrán",
        correctAnswer = "biran",
        keyboardKeys = listOf("b", "i", "r", "a", "n", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "必然"
    ),

    Exercise(
        id = "u181_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pasti, memastikan",
        sentenceWithBlank = "确定 (________)",
        targetHanzi = "确定",
        targetPinyin = "quèdìng",
        correctAnswer = "queding",
        keyboardKeys = listOf("q", "u", "e", "d", "i", "n", "g", "a", "o", "h", "s", "t"),
        audioToSpeak = "确定"
    ),

    Exercise(
        id = "u181_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 是 必然 的 结果。",
        targetPinyin = "Zhè shì bìrán de jiéguǒ.",
        targetTranslation = "Ini adalah hasil yang tak terelakkan.",
        correctAnswer = "Ini adalah hasil yang tak terelakkan.",
        audioToSpeak = "这是必然的结果。",
        options = listOf(
            "Ini adalah hasil yang tak terelakkan.",
            "Hari ini benar-benar terlalu panas.",
            "Hal ini sama sekali tidak ada masalah.",
            "Masakan restoran ini memang enak."
        )
    ),

    Exercise(
        id = "u181_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "你 确定 明天 会 来 吗？",
        targetPinyin = "Nǐ quèdìng míngtiān huì lái ma?",
        targetTranslation = "Apakah kamu yakin besok akan datang?",
        correctAnswer = "Apakah kamu yakin besok akan datang?",
        illustrationRes = 0,
        audioToSpeak = "你确定明天会来吗？",
        options = listOf(
            "Apakah kamu yakin besok akan datang?",
            "Masakan restoran ini memang enak.",
            "Besok mungkin akan turun hujan.",
            "Kamu punya pertanyaan apa?"
        )
    ),

    Exercise(
        id = "u181_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ini adalah hasil yang tak terelakkan.",
        targetHanzi = "这 是 必然 的 结果。",
        targetPinyin = "Zhè shì bìrán de jiéguǒ.",
        wordChips = listOf("是:shì", "结果。:jiéguǒ.", "必然:bìrán", "的:de", "这:Zhè"),
        correctAnswer = "这,是,必然,的,结果。",
        illustrationRes = 0,
        audioToSpeak = "这是必然的结果。"
    ),

    Exercise(
        id = "u181_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Apakah kamu yakin besok akan datang?",
        targetHanzi = "你 确定 明天 会 来 吗？",
        targetPinyin = "Nǐ quèdìng míngtiān huì lái ma?",
        wordChips = listOf("明天:míngtiān", "确定:quèdìng", "来:lái", "会:huì", "你:Nǐ", "吗？:ma?"),
        correctAnswer = "你,确定,明天,会,来,吗？",
        audioToSpeak = "你确定明天会来吗？"
    )
)
