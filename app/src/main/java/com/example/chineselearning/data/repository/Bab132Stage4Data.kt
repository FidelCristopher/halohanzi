package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab132Stage4Part1Exercises = listOf(
    Exercise(
        id = "u132_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这条路很直。",
        targetPinyin = "Zhètiáo lù hěn zhí.",
        targetTranslation = "Jalan ini sangat lurus.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("直。:zhí.", "路:lù", "很:hěn", "这条:Zhètiáo"),
        correctAnswer = "这条,路,很,直。",
        audioToSpeak = "这条路很直。"
    ),
    Exercise(
        id = "u132_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他工作特别拼。",
        targetPinyin = "Tā gōngzuò tèbié pīn.",
        targetTranslation = "Dia bekerja sangat keras.",
        dialogueSpeakerText = "请问，可以介绍一下你自己吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ jièshào yíxià nǐ zìjǐ ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("工作:gōngzuò", "特别:tèbié", "拼。:pīn.", "他:Tā"),
        correctAnswer = "他,工作,特别,拼。",
        audioToSpeak = "他工作特别拼。"
    ),
    Exercise(
        id = "u132_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这条路很直。",
        targetPinyin = "Zhètiáo lù hěn zhí.",
        targetTranslation = "Jalan ini sangat lurus.",
        sentenceWithBlank = "____ 路 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这条:Zhètiáo", "直。:zhí.", "路:lù", "很:hěn"),
        correctAnswer = "这条,直。",
        audioToSpeak = "这条路很直。"
    ),
    Exercise(
        id = "u132_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他工作特别拼。",
        targetPinyin = "Tā gōngzuò tèbié pīn.",
        targetTranslation = "Dia bekerja sangat keras.",
        sentenceWithBlank = "____ 工作 特别 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "拼。:pīn.", "工作:gōngzuò", "特别:tèbié"),
        correctAnswer = "他,拼。",
        audioToSpeak = "他工作特别拼。"
    ),
    Exercise(
        id = "u132_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "拼",
        targetPinyin = "pīn",
        targetTranslation = "berjuang keras, menyusun",
        correctAnswer = "berjuang keras, menyusun",
        audioToSpeak = "拼",
        pictureOptions = listOf(
            PictureOption("u132_s4_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u132_s4_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u132_s4_p1_opt1_1", "berjuang keras, menyusun", "", R.drawable.art_edu_author, true),
            PictureOption("u132_s4_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u132_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "需",
        targetPinyin = "xū",
        targetTranslation = "membutuhkan",
        correctAnswer = "membutuhkan",
        audioToSpeak = "需",
        pictureOptions = listOf(
            PictureOption("u132_s4_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u132_s4_p1_opt2_1", "membutuhkan", "", R.drawable.art_hobby_painting, true),
            PictureOption("u132_s4_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u132_s4_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u132_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "直",
        targetPinyin = "zhí",
        targetTranslation = "lurus, langsung",
        correctAnswer = "lurus, langsung",
        audioToSpeak = "直",
        pictureOptions = listOf(
            PictureOption("u132_s4_p1_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u132_s4_p1_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u132_s4_p1_q3_pc1_opt4", "lurus, langsung", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u132_s4_p1_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u132_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u132_s4_p1_m3_1", "拼", "pīn", "berjuang keras, menyusun"),
            MatchPairItem("u132_s4_p1_m3_2", "需", "xū", "membutuhkan"),
            MatchPairItem("u132_s4_p1_m3_3", "直", "zhí", "lurus, langsung")
        )
    ),

    Exercise(
        id = "u132_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berjuang keras, menyusun",
        sentenceWithBlank = "拼 (________)",
        targetHanzi = "拼",
        targetPinyin = "pīn",
        correctAnswer = "pin",
        keyboardKeys = listOf("p", "i", "n", "a", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "拼"
    ),

    Exercise(
        id = "u132_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membutuhkan",
        sentenceWithBlank = "需 (________)",
        targetHanzi = "需",
        targetPinyin = "xū",
        correctAnswer = "xu",
        keyboardKeys = listOf("x", "u", "a", "e", "i", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "需"
    ),

    Exercise(
        id = "u132_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这条 路 很 直。",
        targetPinyin = "Zhètiáo lù hěn zhí.",
        targetTranslation = "Jalan ini sangat lurus.",
        correctAnswer = "Jalan ini sangat lurus.",
        audioToSpeak = "这条路很直。",
        options = listOf(
            "Jalan ini sangat lurus.",
            "Dia mengemudi dengan sangat mahir.",
            "Para atlet setiap hari tekun berlatih keras.",
            "Banyak berlatih baru bisa mahir menguasai keahlian ini."
        )
    ),

    Exercise(
        id = "u132_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 工作 特别 拼。",
        targetPinyin = "Tā gōngzuò tèbié pīn.",
        targetTranslation = "Dia bekerja sangat keras.",
        correctAnswer = "Dia bekerja sangat keras.",
        illustrationRes = 0,
        audioToSpeak = "他工作特别拼。",
        options = listOf(
            "Dia bekerja sangat keras.",
            "Kamu ikuti saja jalan ini lurus ke depan.",
            "Di tempat umum dilarang merokok.",
            "Persaingan di dunia kerja sangat sengit."
        )
    ),

    Exercise(
        id = "u132_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jalan ini sangat lurus.",
        targetHanzi = "这条 路 很 直。",
        targetPinyin = "Zhètiáo lù hěn zhí.",
        wordChips = listOf("直。:zhí.", "路:lù", "很:hěn", "这条:Zhètiáo"),
        correctAnswer = "这条,路,很,直。",
        illustrationRes = 0,
        audioToSpeak = "这条路很直。"
    ),

    Exercise(
        id = "u132_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia bekerja sangat keras.",
        targetHanzi = "他 工作 特别 拼。",
        targetPinyin = "Tā gōngzuò tèbié pīn.",
        wordChips = listOf("工作:gōngzuò", "特别:tèbié", "拼。:pīn.", "他:Tā"),
        correctAnswer = "他,工作,特别,拼。",
        audioToSpeak = "他工作特别拼。"
    )
)

val bab132Stage4Part2Exercises = listOf(
    Exercise(
        id = "u132_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "需",
        targetPinyin = "xū",
        targetTranslation = "membutuhkan",
        correctAnswer = "membutuhkan",
        audioToSpeak = "需",
        pictureOptions = listOf(
            PictureOption("u132_s4_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u132_s4_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u132_s4_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u132_s4_p2_opt1_1", "membutuhkan", "", R.drawable.art_cal_today, true)
        )
    ),

    Exercise(
        id = "u132_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "直",
        targetPinyin = "zhí",
        targetTranslation = "lurus, langsung",
        correctAnswer = "lurus, langsung",
        audioToSpeak = "直",
        pictureOptions = listOf(
            PictureOption("u132_s4_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u132_s4_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u132_s4_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u132_s4_p2_opt2_1", "lurus, langsung", "", R.drawable.art_cal_week_cycle, true)
        )
    ),

    Exercise(
        id = "u132_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "拼",
        targetPinyin = "pīn",
        targetTranslation = "berjuang keras, menyusun",
        correctAnswer = "berjuang keras, menyusun",
        audioToSpeak = "拼",
        pictureOptions = listOf(
            PictureOption("u132_s4_p2_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u132_s4_p2_q3_pc1_opt4", "berjuang keras, menyusun", "", R.drawable.art_edu_author, true),
            PictureOption("u132_s4_p2_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u132_s4_p2_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u132_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u132_s4_p2_m3_1", "拼", "pīn", "berjuang keras, menyusun"),
            MatchPairItem("u132_s4_p2_m3_2", "需", "xū", "membutuhkan"),
            MatchPairItem("u132_s4_p2_m3_3", "直", "zhí", "lurus, langsung")
        )
    ),

    Exercise(
        id = "u132_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membutuhkan",
        sentenceWithBlank = "需 (________)",
        targetHanzi = "需",
        targetPinyin = "xū",
        correctAnswer = "xu",
        keyboardKeys = listOf("x", "u", "a", "e", "i", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "需"
    ),

    Exercise(
        id = "u132_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lurus, langsung",
        sentenceWithBlank = "直 (________)",
        targetHanzi = "直",
        targetPinyin = "zhí",
        correctAnswer = "zhi",
        keyboardKeys = listOf("z", "h", "i", "a", "e", "o", "u", "n", "g", "s", "t", "l"),
        audioToSpeak = "直"
    ),

    Exercise(
        id = "u132_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "完成 这项 任务需 大家 共同 努力。",
        targetPinyin = "Wánchéng zhèxiàng rènwuxū dàjiā gòngtóng nǔlì.",
        targetTranslation = "Menyelesaikan tugas ini membutuhkan usaha bersama.",
        correctAnswer = "Menyelesaikan tugas ini membutuhkan usaha bersama.",
        audioToSpeak = "完成这项任务需大家共同努力。",
        options = listOf(
            "Menyelesaikan tugas ini membutuhkan usaha bersama.",
            "Para atlet setiap hari tekun berlatih keras.",
            "Banyak berlatih baru bisa mahir menguasai keahlian ini.",
            "Jalan ini sangat lurus."
        )
    ),

    Exercise(
        id = "u132_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "你顺着 这条 路 一直 往前 走。",
        targetPinyin = "Nǐshùnzhe zhètiáo lù yìzhí wǎngqián zǒu.",
        targetTranslation = "Kamu ikuti saja jalan ini lurus ke depan.",
        correctAnswer = "Kamu ikuti saja jalan ini lurus ke depan.",
        illustrationRes = 0,
        audioToSpeak = "你顺着这条路一直往前走。",
        options = listOf(
            "Kamu ikuti saja jalan ini lurus ke depan.",
            "Di tempat umum dilarang merokok.",
            "Persaingan di dunia kerja sangat sengit.",
            "Detail sering kali mencerminkan kualitas seseorang."
        )
    ),

    Exercise(
        id = "u132_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menyelesaikan tugas ini membutuhkan usaha bersama.",
        targetHanzi = "完成 这项 任务需 大家 共同 努力。",
        targetPinyin = "Wánchéng zhèxiàng rènwuxū dàjiā gòngtóng nǔlì.",
        wordChips = listOf("任务需:rènwuxū", "完成:Wánchéng", "共同:gòngtóng", "大家:dàjiā", "努力。:nǔlì.", "这项:zhèxiàng"),
        correctAnswer = "完成,这项,任务需,大家,共同,努力。",
        illustrationRes = 0,
        audioToSpeak = "完成这项任务需大家共同努力。"
    ),

    Exercise(
        id = "u132_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kamu ikuti saja jalan ini lurus ke depan.",
        targetHanzi = "你顺着 这条 路 一直 往前 走。",
        targetPinyin = "Nǐshùnzhe zhètiáo lù yìzhí wǎngqián zǒu.",
        wordChips = listOf("往前:wǎngqián", "这条:zhètiáo", "走。:zǒu.", "一直:yìzhí", "你顺着:Nǐshùnzhe", "路:lù"),
        correctAnswer = "你顺着,这条,路,一直,往前,走。",
        audioToSpeak = "你顺着这条路一直往前走。"
    )
)
